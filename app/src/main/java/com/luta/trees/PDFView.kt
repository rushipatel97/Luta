package com.luta.trees

import android.animation.Animator
import android.animation.AnimatorListenerAdapter
import android.animation.ValueAnimator
import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Matrix
import android.graphics.Paint
import android.graphics.PointF
import android.graphics.Rect
import android.graphics.RectF
import android.graphics.pdf.PdfRenderer
import android.os.Handler
import android.os.Message
import android.os.Parcel
import android.os.ParcelFileDescriptor
import android.os.Parcelable
import android.util.AttributeSet
import android.util.Log
import android.util.LruCache
import android.util.Range
import android.view.GestureDetector
import android.view.MotionEvent
import android.view.View
import android.view.animation.DecelerateInterpolator
import androidx.annotation.DrawableRes
import com.jakewharton.disklrucache.DiskLruCache
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.FileInputStream
import java.io.FileOutputStream
import java.lang.ref.WeakReference
import java.math.BigInteger
import java.net.HttpURLConnection
import java.net.URL
import java.security.MessageDigest
import java.security.NoSuchAlgorithmException
import java.util.concurrent.Executors
import java.util.concurrent.Future
import kotlin.math.abs
import kotlin.math.max
import kotlin.math.min
import kotlin.math.sqrt

class PDFView @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null, defStyleAttr: Int = 0
) : View(context, attrs, defStyleAttr) {

    private val TAG: String = PDFView::class.java.simpleName

    companion object {
        private val EXECUTOR_SERVICE = Executors.newFixedThreadPool(3)
    }

    private enum class TouchState {
        SINGLE_POINTER,
        MULTI_POINTER,
        IDLE,
    }

    private var mPdfRenderer: PdfRenderer? = null
    private var mPdfName: String? = null
    private val mPagePlaceHolders = mutableListOf<PageRect>()
    private val mLoadingPages = mutableListOf<DrawingPage>()
    private var mScalingPages = mutableListOf<DrawingPage>()
    private var mPdfTotalWidth: Float = 0f
    private var mPdfTotalHeight: Float = 0f
    private val mGestureDetector by lazy {
        GestureDetector(
            context,
            OnPDFGestureListener(this)
        )
    }
    private val mPDFHandler: PDFHandler = PDFHandler(this)
    private val mPDFPaint: Paint
    private val mDividerPaint: Paint
    private val mDividerHeight = dp2px(8).toFloat()

    private var mCanvasScale: Float = 1f
    private var mCanvasTranslate: PointF = PointF()
    private var mMultiFingerCenterPointStart: PointF = PointF()
    private var mScaleStart: Float = mCanvasScale
    private var mMultiFingerDistanceStart: Float = 0f
    private var mZoomTranslateStart: PointF = PointF()
    private var mCanZoom = true
    private var mMaxScale = 10f
    private var mMinScale = 1f

    private var mFlingAnim: ValueAnimator? = null

    private var mTouchState = TouchState.IDLE

    private var mCurrentPageIndex = 0

    private var mCreateLoadingPagesFuture: Future<*>? = null
    private var mCreateScalingPagesFuture: Future<*>? = null
    private var mInitPageFramesFuture: Future<*>? = null
    private var mOffscreenPageLimit = 2
    private val mLoadingPagesBitmapMemoryCache: LruCache<String, Bitmap>
    private val mLoadingPagesBitmapDiskCache: DiskLruCache
    private var mOnPageChangedListener: OnPageChangedListener? = null
    private var mWaterMark: Bitmap? = null
    private val mWaterMarkSrcRect: Rect by lazy { Rect() }
    private val mWaterMarkDestRect: RectF by lazy { RectF() }

    init {
        mLoadingPagesBitmapMemoryCache = LruCache<String, Bitmap>(mOffscreenPageLimit * 2 + 1)
        mLoadingPagesBitmapDiskCache = DiskLruCache.open(context.cacheDir, 1, 1, 1024 * 1024 * 100)
        mPDFPaint = Paint()
        mPDFPaint.color = Color.WHITE
        mPDFPaint.isAntiAlias = true
        mPDFPaint.isFilterBitmap = true
        mPDFPaint.isDither = true
        mDividerPaint = Paint()
        mDividerPaint.color = Color.GRAY
        mDividerPaint.isAntiAlias = true
    }

    fun showPdfFromUrl(fileUrl: String) {
        try {
            val file = File("${context.filesDir}${File.separator}${md5(fileUrl)}.pdf")
            val filePath = file.path
            if (file.exists()) {
                showPdfFromPath(filePath)
            } else {
                EXECUTOR_SERVICE.submit(
                    PdfDownloadTask(
                        this,
                        fileUrl,
                        filePath
                    )
                )
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun showPdfFromPath(filePath: String) {
        try {
            val file = File(filePath)
            val parcelFileDescriptor =
                ParcelFileDescriptor.open(file, ParcelFileDescriptor.MODE_READ_ONLY)
            closePdfRenderer()
            mPdfRenderer = PdfRenderer(parcelFileDescriptor)
            mPdfName = file.name
            mInitPageFramesFuture = null
            invalidate()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    fun setOffscreenPageLimit(limit: Int) {
        if (limit < 1) throw IllegalArgumentException("limit must >= 1")
        if (limit != mOffscreenPageLimit)
            mOffscreenPageLimit = limit
    }

    fun setOnPageChangedListener(listener: OnPageChangedListener) {
        this.mOnPageChangedListener = listener
    }

    fun isCanZoom(canZoom: Boolean) {
        this.mCanZoom = canZoom
    }

    fun setMaxScale(maxScale: Float) {
        this.mMaxScale = min(maxScale, 20f)
    }

    fun setWatermark(@DrawableRes waterMark: Int) {
        mWaterMark = BitmapFactory.decodeResource(resources, waterMark)
        mWaterMarkSrcRect.set(0, 0, mWaterMark!!.width, mWaterMark!!.height)
    }

    private fun initWatermarkDestRect() {
        mWaterMark ?: return
        val destWidth = mPdfTotalWidth / 2f
        val scale = destWidth / mWaterMarkSrcRect.width()
        val destHeight = mWaterMarkSrcRect.height() * scale
        mWaterMarkDestRect.set(
            0f,
            0f,
            destWidth,
            destHeight
        )
    }

    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        val widthSpecMode = MeasureSpec.getMode(widthMeasureSpec)
        val heightSpecMode = MeasureSpec.getMode(heightMeasureSpec)
        val parentWidth = MeasureSpec.getSize(widthMeasureSpec)
        val parentHeight = MeasureSpec.getSize(heightMeasureSpec)
        val resizeWidth = widthSpecMode != MeasureSpec.EXACTLY
        val resizeHeight = heightSpecMode != MeasureSpec.EXACTLY
        var width = parentWidth
        var height = parentHeight
        width = width.coerceAtLeast(suggestedMinimumWidth)
        height = height.coerceAtLeast(suggestedMinimumHeight)
        setMeasuredDimension(width, height)
        if (mInitPageFramesFuture == null)
            mInitPageFramesFuture = EXECUTOR_SERVICE.submit(
                InitPdfFramesTask(this)
            )
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        if (mPagePlaceHolders.isEmpty()) return
        canvas.save()
        preDraw(canvas)
        drawPlaceHolderAndDivider(canvas)
        drawLoadingPages(canvas)
        drawEdgeDivider(canvas)
        canvas.restore()
        drawScalingPages(canvas)
        preDraw(canvas)
        drawLoadingWaterMarks(canvas)
    }

    private fun preDraw(canvas: Canvas) {
        canvas.translate(mCanvasTranslate.x, mCanvasTranslate.y)
        canvas.scale(mCanvasScale, mCanvasScale)
    }

    private fun drawPlaceHolderAndDivider(canvas: Canvas) {
        mPagePlaceHolders.forEachIndexed { index, pageRect ->
            val fillWidthRect = pageRect.fillWidthRect
            canvas.drawRect(fillWidthRect, mPDFPaint)
            if (index < mPagePlaceHolders.lastIndex)
                canvas.drawRect(
                    paddingLeft.toFloat(),
                    fillWidthRect.bottom,
                    measuredWidth - paddingRight.toFloat(),
                    fillWidthRect.bottom + mDividerHeight,
                    mDividerPaint
                )
        }
    }

    private fun drawLoadingWaterMarks(canvas: Canvas) {
        mWaterMark ?: return

        val left = (mPdfTotalWidth - mWaterMarkDestRect.width()) / 2
        mLoadingPages.filter { page ->
            page.pageRect?.fillWidthRect != null
                    && page.bitmap != null
        }
            .forEach {
                val fillWidthRect = it.pageRect!!.fillWidthRect
                mWaterMarkDestRect.offsetTo(
                    left,
                    fillWidthRect.centerY() - mWaterMarkDestRect.height() / 2
                )
                canvas.drawBitmap(mWaterMark!!, mWaterMarkSrcRect, mWaterMarkDestRect, mPDFPaint)
            }
    }

    private fun drawLoadingPages(canvas: Canvas) {
        mLoadingPages.filter { page ->
            val isScaling = page.pageIndex in mScalingPages.map { it.pageIndex }
            page.pageRect?.fillWidthRect != null
                    && page.bitmap != null
                    && !isScaling
        }
            .forEach {
                val fillWidthScale = it.pageRect!!.fillWidthScale
                val fillWidthRect = it.pageRect.fillWidthRect
                canvas.save()
                canvas.translate(fillWidthRect.left, fillWidthRect.top)
                canvas.scale(fillWidthScale, fillWidthScale)
                canvas.drawBitmap(it.bitmap!!, 0f, 0f, mPDFPaint)
                canvas.restore()
            }
    }

    private fun drawScalingPages(canvas: Canvas) {
        mScalingPages.filter {
            it.pageRect?.fillWidthRect != null && it.bitmap != null
        }
            .forEach {
                val fillWidthRect = it.pageRect!!.fillWidthRect
                canvas.drawBitmap(
                    it.bitmap!!,
                    fillWidthRect.left,
                    fillWidthRect.top,
                    mPDFPaint
                )
            }
    }

    private fun drawEdgeDivider(canvas: Canvas) {
        val firstPageRect = mPagePlaceHolders.first().fillWidthRect
        val lastPageRect = mPagePlaceHolders.last().fillWidthRect
        canvas.drawRect(
            paddingLeft.toFloat(),
            firstPageRect.top,
            paddingLeft.toFloat() + mDividerHeight,
            lastPageRect.bottom,
            mDividerPaint
        )
        canvas.drawRect(
            width - paddingLeft.toFloat() - mDividerHeight,
            firstPageRect.top,
            width - paddingLeft.toFloat(),
            lastPageRect.bottom,
            mDividerPaint
        )
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        clearScalingPages()
        var handled = false
        when (event.actionMasked) {
            MotionEvent.ACTION_DOWN -> {
                debug("onTouchEvent-ACTION_DOWN")
                mTouchState =
                    TouchState.SINGLE_POINTER
                stopFlingAnimIfNeeded()
                mGestureDetector.onTouchEvent(event)
                handled = true
            }

            MotionEvent.ACTION_POINTER_DOWN -> {
                debug("onTouchEvent-ACTION_POINTER_DOWN")
                mTouchState =
                    TouchState.MULTI_POINTER
                stopFlingAnimIfNeeded()
                handled = onZoomTouchEvent(event)
            }

            MotionEvent.ACTION_MOVE -> {
                debug("onTouchEvent-ACTION_MOVE")
                handled = when (mTouchState) {
                    TouchState.SINGLE_POINTER -> mGestureDetector.onTouchEvent(event)
                    TouchState.MULTI_POINTER -> onZoomTouchEvent(event)
                    else -> false
                }
            }

            MotionEvent.ACTION_UP -> {
                debug("onTouchEvent-ACTION_UP")
                handled = when (mTouchState) {
                    TouchState.SINGLE_POINTER -> {
                        val isFling = mGestureDetector.onTouchEvent(event)
                        if (!isFling) {
                            submitCreateLoadingPagesTask()
                        }
                        true
                    }

                    TouchState.MULTI_POINTER -> onZoomTouchEvent(event)
                    else -> false
                }
                mTouchState = TouchState.IDLE
            }
        }
        return handled || super.onTouchEvent(event)
    }

    private fun onZoomTouchEvent(event: MotionEvent): Boolean {
        if (!mCanZoom) return false

        when (event.actionMasked) {
            MotionEvent.ACTION_POINTER_DOWN -> {
                debug("onZoomTouchEvent-ACTION_POINTER_DOWN")
                mMultiFingerDistanceStart =
                    distance(
                        event.getX(0),
                        event.getX(1),
                        event.getY(0),
                        event.getY(1)
                    )
                mScaleStart = mCanvasScale
                mMultiFingerCenterPointStart.set(
                    (event.getX(0) + event.getX(1)) / 2,
                    (event.getY(0) + event.getY(1)) / 2
                )
                mZoomTranslateStart.set(mCanvasTranslate)

                return mCanZoom
            }

            MotionEvent.ACTION_MOVE -> {
                debug("onZoomTouchEvent-ACTION_MOVE")
                if (event.pointerCount < 2) return false
                val multiFingerDistanceEnd =
                    distance(
                        event.getX(0),
                        event.getX(1),
                        event.getY(0),
                        event.getY(1)
                    )
                val tempScale = (multiFingerDistanceEnd / mMultiFingerDistanceStart) * mScaleStart
                mCanvasScale = when (tempScale) {
                    in 0f..mMinScale -> mMinScale
                    in mMinScale..mMaxScale -> tempScale
                    else -> mMaxScale
                }

                val centerPointEndX = (event.getX(0) + event.getX(1)) / 2
                val centerPointEndY = (event.getY(0) + event.getY(1)) / 2
                val vLeftStart: Float = mMultiFingerCenterPointStart.x - mZoomTranslateStart.x
                val vTopStart: Float = mMultiFingerCenterPointStart.y - mZoomTranslateStart.y
                val vLeftNow: Float = vLeftStart * (mCanvasScale / mScaleStart)
                val vTopNow: Float = vTopStart * (mCanvasScale / mScaleStart)
                val canTranslateXRange = getCanTranslateXRange()
                val canTranslateYRange = getCanTranslateYRange()
                val tempTranslateX = centerPointEndX - vLeftNow
                val tempTranslateY = centerPointEndY - vTopNow
                val nextTranslateX = when {
                    tempTranslateX in canTranslateXRange -> tempTranslateX
                    tempTranslateX > canTranslateXRange.upper -> canTranslateXRange.upper
                    else -> canTranslateXRange.lower
                }
                val nextTranslateY = when {
                    tempTranslateY in canTranslateYRange -> tempTranslateY
                    tempTranslateY > canTranslateYRange.upper -> canTranslateYRange.upper
                    else -> canTranslateYRange.lower
                }
                mCanvasTranslate.set(nextTranslateX, nextTranslateY)
                invalidate()
                calculateCurrentPageIndex()
                return true
            }

            MotionEvent.ACTION_UP -> {
                debug("onZoomTouchEvent-ACTION_UP")
                submitCreateLoadingPagesTask()
                return true
            }
        }
        return false
    }

    private fun closePdfRenderer() {
        if (mPdfRenderer != null) {
            mPdfRenderer?.close()
            mPdfRenderer = null
        }
    }

    private fun calculateCurrentPageIndex() {
        val translateY = mCanvasTranslate.y
        for (index in mPagePlaceHolders.indices) {
            val pageRect = mPagePlaceHolders[index].fillWidthRect
            val offset = measuredHeight * 0.4
            if (abs(translateY) + offset > pageRect.top * mCanvasScale
                && abs(translateY) + offset <= (pageRect.bottom + mDividerHeight) * mCanvasScale
            ) {
                if (index != mCurrentPageIndex) {
                    mOnPageChangedListener?.onPageChanged(index, mPagePlaceHolders.size)
                }
                mCurrentPageIndex = index
                debug("calculateCurrentPageIndex-mCurrentPageIndex:$mCurrentPageIndex")
                return
            }
        }
        debug("calculateCurrentPageIndex-LoopFinish:$mCurrentPageIndex")
    }

    private fun startFlingAnim(distanceX: Float, distanceY: Float) {
        var animDuration = (max(abs(distanceX), abs(distanceY)) / 20).toLong()
        when (animDuration) {
            in 0 until 100 -> animDuration = 400
            in 100 until 600 -> animDuration = 600
        }

        debug("startFlingAnim--distanceX-$distanceX--distanceY-$distanceY--animDuration-$animDuration")
        mFlingAnim = ValueAnimator().apply {
            setFloatValues(0f, 1f)
            duration = animDuration
            interpolator = DecelerateInterpolator()
            addUpdateListener(
                PDFFlingAnimUpdateListener(
                    this@PDFView,
                    distanceX,
                    distanceY
                )
            )
            addListener(
                PdfFlingAnimListenerAdapter(
                    this@PDFView
                )
            )
            start()
        }
    }

    private fun submitCreateLoadingPagesTask() {
        if (mCreateLoadingPagesFuture?.isDone != true)
            mCreateLoadingPagesFuture?.cancel(true)
        mCreateLoadingPagesFuture =
            EXECUTOR_SERVICE.submit(
                PdfPageToBitmapTask(this)
            )
    }

    private fun submitCreateScalingPagesTask() {
        if (mTouchState != TouchState.IDLE) return

        if (mCreateScalingPagesFuture?.isDone != true)
            mCreateScalingPagesFuture?.cancel(true)
        mCreateScalingPagesFuture =
            EXECUTOR_SERVICE.submit(
                CreateScalingPageBitmapTask(this)
            )
    }

    private fun clearScalingPages() {
        if (mCreateScalingPagesFuture?.isDone != true)
            mCreateScalingPagesFuture?.cancel(true)
        mScalingPages.clear()
        invalidate()
    }

    private fun stopFlingAnimIfNeeded() {
        mFlingAnim?.cancel()
    }

    private fun getCanTranslateXRange(): Range<Float> {
        return Range(min(-(mCanvasScale * mPdfTotalWidth - width), 0f), 0f)
    }

    private fun getCanTranslateYRange(): Range<Float> {
        return Range(min(-(mCanvasScale * mPdfTotalHeight - height), 0f), 0f)
    }

    private fun debug(message: String, vararg args: Any) {
        Log.d(TAG, String.format(message, *args))
    }

    private fun distance(
        x0: Float,
        x1: Float,
        y0: Float,
        y1: Float
    ): Float {
        val x = x0 - x1
        val y = y0 - y1
        return sqrt(x * x + y * y.toDouble()).toFloat()
    }

    private fun dp2px(dp: Int): Int {
        return (resources.displayMetrics.density * dp + 0.5).toInt()
    }

    private class PDFHandler(pdfView: PDFView) : Handler() {

        companion object {
            const val MESSAGE_INIT_PDF_PLACE_HOLDER = 1
            const val MESSAGE_CREATE_LOADING_PDF_BITMAP = 2
            const val MESSAGE_CREATE_SCALED_BITMAP = 3
            const val MESSAGE_PDF_DOWNLOAD_SUCCESS = 4
        }

        private val mWeakReference = WeakReference(pdfView)
        override fun handleMessage(msg: Message) {
            super.handleMessage(msg)
            val pdfView = mWeakReference.get() ?: return
            when (msg.what) {
                MESSAGE_PDF_DOWNLOAD_SUCCESS -> {
                    pdfView.requestLayout()
                    pdfView.showPdfFromPath(msg.obj as String)
                }

                MESSAGE_INIT_PDF_PLACE_HOLDER -> {
                    pdfView.debug("handleMessage-MESSAGE_INIT_PDF_PLACE_HOLDER")
                    val tempPagePlaceHolders = msg.data.getParcelableArrayList<PageRect>("list")
                    if (!tempPagePlaceHolders.isNullOrEmpty()) {
                        pdfView.mPdfTotalHeight = tempPagePlaceHolders.last().fillWidthRect.bottom
                        pdfView.mPdfTotalWidth = pdfView.width.toFloat()
                        pdfView.mPagePlaceHolders.addAll(tempPagePlaceHolders)
                        pdfView.invalidate()
                        pdfView.submitCreateLoadingPagesTask()
                        pdfView.mOnPageChangedListener?.onPageChanged(
                            pdfView.mCurrentPageIndex,
                            tempPagePlaceHolders.size
                        )
                        pdfView.initWatermarkDestRect()
                    }
                }

                MESSAGE_CREATE_LOADING_PDF_BITMAP -> {
                    pdfView.debug("handleMessage-MESSAGE_CREATE_LOADING_PDF_BITMAP-currentPageIndex:${pdfView.mCurrentPageIndex}")
                    val calculatedPageIndex = msg.data.getInt("index")
                    val tempLoadingPages = msg.data.getParcelableArrayList<DrawingPage>("list")
                    if (pdfView.mCurrentPageIndex != calculatedPageIndex) {
                        return
                    }
                    if (!tempLoadingPages.isNullOrEmpty()) {
                        pdfView.mLoadingPages.clear()
                        pdfView.mLoadingPages.addAll(tempLoadingPages)
                        pdfView.invalidate()
                        pdfView.submitCreateScalingPagesTask()
                    }
                }

                MESSAGE_CREATE_SCALED_BITMAP -> {
                    val calculatedPageIndex = msg.data.getInt("index")
                    val tempScalingPages = msg.data.getParcelableArrayList<DrawingPage>("list")
                    if (pdfView.mCurrentPageIndex != calculatedPageIndex) {
                        return
                    }
                    if (!tempScalingPages.isNullOrEmpty()) {
                        pdfView.mScalingPages.clear()
                        pdfView.mScalingPages.addAll(tempScalingPages)
                        pdfView.invalidate()
                    }
                }
            }
        }

    }

    private class OnPDFGestureListener(pdfView: PDFView) :
        GestureDetector.SimpleOnGestureListener() {
        private val mWeakReference = WeakReference(pdfView)

        override fun onSingleTapConfirmed(e: MotionEvent): Boolean {
            mWeakReference.get()?.performClick()
            return true
        }

        override fun onScroll(
            e1: MotionEvent?,
            e2: MotionEvent,
            distanceX: Float,
            distanceY: Float
        ): Boolean {
            val pdfView = mWeakReference.get() ?: return false
            val canTranslateXRange = pdfView.getCanTranslateXRange()
            val canTranslateYRange = pdfView.getCanTranslateYRange()
            val tempTranslateX = pdfView.mCanvasTranslate.x - distanceX
            val tempTranslateY = pdfView.mCanvasTranslate.y - distanceY
            val nextTranslateX = when {
                tempTranslateX in canTranslateXRange -> tempTranslateX
                tempTranslateX > canTranslateXRange.upper -> canTranslateXRange.upper
                else -> canTranslateXRange.lower
            }
            val nextTranslateY = when {
                tempTranslateY in canTranslateYRange -> tempTranslateY
                tempTranslateY > canTranslateYRange.upper -> canTranslateYRange.upper
                else -> canTranslateYRange.lower
            }
            pdfView.mCanvasTranslate.set(nextTranslateX, nextTranslateY)
            pdfView.invalidate()
            pdfView.calculateCurrentPageIndex()
            pdfView.debug("onScroll-distanceX:${distanceX}-distanceY:${distanceY}")
            return false
        }

        override fun onFling(
            e1: MotionEvent?,
            e2: MotionEvent,
            velocityX: Float,
            velocityY: Float
        ): Boolean {
            val pdfView = mWeakReference.get() ?: return false
            mWeakReference.get()?.debug("onFling-velocityX:${velocityX}-velocityY:${velocityY}")
            if (
                e1 != null && e2 != null
                && (abs(e1.x - e2.x) > 100 || abs(e1.y - e2.y) > 100)
                && (abs(velocityX) > 500 || abs(velocityY) > 500)
            ) {
                val canTranslateXRange = pdfView.getCanTranslateXRange()
                val canTranslateYRange = pdfView.getCanTranslateYRange()
                val tempTranslateX = pdfView.mCanvasTranslate.x + velocityX * 0.75f
                val tempTranslateY = pdfView.mCanvasTranslate.y + velocityY * 0.75f
                val endTranslateX = when {
                    tempTranslateX in canTranslateXRange -> tempTranslateX
                    tempTranslateX > canTranslateXRange.upper -> canTranslateXRange.upper
                    else -> canTranslateXRange.lower
                }
                val endTranslateY = when {
                    tempTranslateY in canTranslateYRange -> tempTranslateY
                    tempTranslateY > canTranslateYRange.upper -> canTranslateYRange.upper
                    else -> canTranslateYRange.lower
                }

                val distanceX = endTranslateX - pdfView.mCanvasTranslate.x
                val distanceY = endTranslateY - pdfView.mCanvasTranslate.y

                pdfView.startFlingAnim(distanceX, distanceY)
                return true
            }

            return super.onFling(e1, e2!!, velocityX, velocityY)
        }
    }

    private class PDFFlingAnimUpdateListener(
        pdfView: PDFView,
        private val distanceX: Float,
        private val distanceY: Float
    ) : ValueAnimator.AnimatorUpdateListener {
        private val mWeakReference = WeakReference(pdfView)
        private val lastCanvasTranslate = PointF(
            pdfView.mCanvasTranslate.x,
            pdfView.mCanvasTranslate.y
        )

        override fun onAnimationUpdate(animation: ValueAnimator) {
            val pdfView = mWeakReference.get() ?: return
            pdfView.clearScalingPages()
            val percent = animation.animatedValue as Float
            pdfView.mCanvasTranslate.x = lastCanvasTranslate.x + distanceX * percent
            pdfView.mCanvasTranslate.y = lastCanvasTranslate.y + distanceY * percent
            pdfView.invalidate()
            pdfView.calculateCurrentPageIndex()
        }
    }

    private class PdfFlingAnimListenerAdapter(pdfView: PDFView) : AnimatorListenerAdapter() {
        private val mWeakReference = WeakReference(pdfView)

        override fun onAnimationCancel(animation: Animator) {
            preLoadPdf()
        }

        override fun onAnimationEnd(animation: Animator) {
            preLoadPdf()
        }

        private fun preLoadPdf() {
            val pdfView = mWeakReference.get() ?: return
            pdfView.submitCreateLoadingPagesTask()
        }
    }

    private class PdfPageToBitmapTask(pdfView: PDFView) : Runnable {
        private val mWeakReference = WeakReference(pdfView)
        override fun run() {
            val pdfView = mWeakReference.get() ?: return
            val tempLoadingPages = arrayListOf<DrawingPage>()
            val pdfRenderer = pdfView.mPdfRenderer ?: return
            val pagePlaceHolders = pdfView.mPagePlaceHolders
            val currentPageIndex = pdfView.mCurrentPageIndex
            val startLoadingIndex = max(0, currentPageIndex - pdfView.mOffscreenPageLimit)
            val endLoadingIndex =
                min(currentPageIndex + pdfView.mOffscreenPageLimit, pagePlaceHolders.lastIndex)
            for (index in startLoadingIndex..endLoadingIndex) {
                val pageRect = pagePlaceHolders[index]
                val fillWidthRect = pageRect.fillWidthRect
                var bitmap = pdfView.getLoadingPagesBitmapFromCache(index)
                if (bitmap == null) {
                    val page = pdfRenderer.openPage(index)
                    bitmap = Bitmap.createBitmap(
                        (fillWidthRect.width() / pageRect.fillWidthScale).toInt(),
                        (fillWidthRect.height() / pageRect.fillWidthScale).toInt(),
                        Bitmap.Config.ARGB_8888
                    )
                    page.render(bitmap, null, null, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
                    page.close()
                    pdfView.putLoadingPagesBitmapToCache(index, bitmap)
                }
                tempLoadingPages.add(
                    DrawingPage(
                        pageRect,
                        bitmap,
                        index
                    )
                )
            }

            val message = Message()
            message.what =
                PDFHandler.MESSAGE_CREATE_LOADING_PDF_BITMAP
            message.data.putInt("index", currentPageIndex)
            message.data.putParcelableArrayList("list", tempLoadingPages)
            pdfView.mPDFHandler.sendMessage(message)
        }
    }

    private class CreateScalingPageBitmapTask(pdfView: PDFView) : Runnable {
        private val mWeakReference = WeakReference(pdfView)
        override fun run() {
            val pdfView = mWeakReference.get() ?: return
            val pdfRenderer = pdfView.mPdfRenderer ?: return
            val pagePlaceHolders = pdfView.mPagePlaceHolders

            val currentPageIndex = pdfView.mCurrentPageIndex
            val currentTranslateY = pdfView.mCanvasTranslate.y
            val currentPageTop = pagePlaceHolders[currentPageIndex].fillWidthRect.top
            pdfView.debug("CreateScalingPageBitmapTask--currentTranslateY:$currentTranslateY-currentPageTop:$currentPageTop")

            val tempScalingPages = arrayListOf<DrawingPage>()

            var startIndex = currentPageIndex
            run {
                for (index in currentPageIndex downTo 0) {
                    if (pagePlaceHolders[index].fillWidthRect.bottom * pdfView.mCanvasScale < abs(
                            currentTranslateY
                        )
                    ) {
                        return@run
                    }
                    startIndex = index
                }
            }
            var endIndex = startIndex
            run {
                for (index in startIndex..pagePlaceHolders.lastIndex) {
                    if (pagePlaceHolders[index].fillWidthRect.top * pdfView.mCanvasScale > abs(
                            currentTranslateY
                        ) + pdfView.measuredHeight - pdfView.paddingTop - pdfView.paddingBottom
                    ) {
                        return@run
                    }
                    endIndex = index
                }
            }

            for (index in startIndex..endIndex) {
                val placeHolderPageRect = pagePlaceHolders[index]
                val fillWidthRect = placeHolderPageRect.fillWidthRect
                val scalingRectTop =
                    max(fillWidthRect.top * pdfView.mCanvasScale - abs(currentTranslateY), 0f)
                val scalingRectBottom =
                    min(
                        fillWidthRect.bottom * pdfView.mCanvasScale - abs(currentTranslateY),
                        pdfView.measuredHeight - pdfView.paddingTop - pdfView.paddingBottom.toFloat()
                    )
                if (scalingRectBottom <= scalingRectTop) continue

                val scalingRect = RectF(
                    0f,
                    scalingRectTop,
                    pdfView.measuredWidth - pdfView.paddingLeft - pdfView.paddingRight.toFloat(),
                    scalingRectBottom
                )

                val bitmap = Bitmap.createBitmap(
                    scalingRect.width().toInt(),
                    scalingRect.height().toInt(),
                    Bitmap.Config.ARGB_8888
                )
                val matrix = Matrix()
                val scale = placeHolderPageRect.fillWidthScale * pdfView.mCanvasScale
                matrix.postScale(scale, scale)
                matrix.postTranslate(
                    pdfView.mCanvasTranslate.x + (pdfView.paddingLeft + pdfView.mDividerHeight) * pdfView.mCanvasScale,
                    min(fillWidthRect.top * pdfView.mCanvasScale + currentTranslateY, 0f)
                )
                val page = pdfRenderer.openPage(index)
                page.render(bitmap, null, matrix, PdfRenderer.Page.RENDER_MODE_FOR_DISPLAY)
                page.close()

                tempScalingPages.add(
                    DrawingPage(
                        PageRect(fillWidthRect = scalingRect),
                        bitmap,
                        index
                    )
                )
            }

            val message = Message()
            message.what =
                PDFHandler.MESSAGE_CREATE_SCALED_BITMAP
            message.data.putInt("index", currentPageIndex)
            message.data.putParcelableArrayList("list", tempScalingPages)
            pdfView.mPDFHandler.sendMessage(message)
        }
    }

    private class InitPdfFramesTask(pdfView: PDFView) : Runnable {
        private val mWeakReference = WeakReference(pdfView)
        override fun run() {
            val pdfView = mWeakReference.get() ?: return
            val pdfRenderer =
                pdfView.mPdfRenderer ?: throw NullPointerException("pdfRenderer is null!")
            val tempPagePlaceHolders = arrayListOf<PageRect>()

            var pdfTotalHeight = 0f
            val left = pdfView.paddingLeft.toFloat() + pdfView.mDividerHeight
            val right =
                pdfView.measuredWidth.toFloat() - pdfView.paddingRight.toFloat() - pdfView.mDividerHeight
            var fillWidthScale: Float
            var scaledHeight: Float
            for (index in 0 until pdfRenderer.pageCount) {
                val page = pdfRenderer.openPage(index)
                fillWidthScale = (right - left) / page.width.toFloat()
                scaledHeight = page.height * fillWidthScale
                if (index != 0)
                    pdfTotalHeight += pdfView.mDividerHeight
                val rect = RectF(left, pdfTotalHeight, right, pdfTotalHeight + scaledHeight)
                pdfTotalHeight = rect.bottom
                tempPagePlaceHolders.add(
                    PageRect(
                        fillWidthScale,
                        rect
                    )
                )
                page.close()
            }

            val message = Message()
            message.what =
                PDFHandler.MESSAGE_INIT_PDF_PLACE_HOLDER
            message.data.putParcelableArrayList("list", tempPagePlaceHolders)
            pdfView.mPDFHandler.sendMessage(message)
        }
    }

    private class PdfDownloadTask(
        pdfView: PDFView,
        private val fileUrl: String,
        private val filePath: String
    ) : Runnable {
        private val mWeakReference = WeakReference(pdfView)
        override fun run() {
            val pdfView = mWeakReference.get() ?: return
            try {
                val httpURLConnection = URL(fileUrl).openConnection() as HttpURLConnection
                val inputStream = httpURLConnection.inputStream
                val buffer = ByteArray(1024)
                var len: Int
                val bos = ByteArrayOutputStream()
                len = inputStream.read(buffer)
                while (len != -1) {
                    bos.write(buffer, 0, len)
                    len = inputStream.read(buffer)
                }
                bos.close()
                inputStream.close()
                val file = File(filePath)
                val fos = FileOutputStream(file)
                fos.write(bos.toByteArray())
                fos.close()

                val message = Message()
                message.what =
                    PDFHandler.MESSAGE_PDF_DOWNLOAD_SUCCESS
                message.obj = filePath
                pdfView.mPDFHandler.sendMessage(message)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    private data class DrawingPage(
        val pageRect: PageRect?,
        val bitmap: Bitmap?,
        val pageIndex: Int
    ) : Parcelable {
        constructor(parcel: Parcel) : this(
            parcel.readParcelable(PageRect::class.java.classLoader),
            parcel.readParcelable(Bitmap::class.java.classLoader),
            parcel.readInt()
        )

        override fun writeToParcel(parcel: Parcel, flags: Int) {
            parcel.writeParcelable(pageRect, flags)
            parcel.writeParcelable(bitmap, flags)
            parcel.writeInt(pageIndex)
        }

        override fun describeContents(): Int {
            return 0
        }

        companion object CREATOR : Parcelable.Creator<DrawingPage> {
            override fun createFromParcel(parcel: Parcel): DrawingPage {
                return DrawingPage(parcel)
            }

            override fun newArray(size: Int): Array<DrawingPage?> {
                return arrayOfNulls(size)
            }
        }
    }

    private class PageRect(
        val fillWidthScale: Float = 1f,
        val fillWidthRect: RectF
    ) : Parcelable {
        constructor(parcel: Parcel) : this(
            parcel.readFloat(),
            parcel.readParcelable(RectF::class.java.classLoader) ?: RectF()
        )

        override fun writeToParcel(parcel: Parcel, flags: Int) {
            parcel.writeFloat(fillWidthScale)
            parcel.writeParcelable(fillWidthRect, flags)
        }

        override fun describeContents(): Int {
            return 0
        }

        companion object CREATOR : Parcelable.Creator<PageRect> {
            override fun createFromParcel(parcel: Parcel): PageRect {
                return PageRect(parcel)
            }

            override fun newArray(size: Int): Array<PageRect?> {
                return arrayOfNulls(size)
            }
        }

    }

    interface OnPageChangedListener {
        fun onPageChanged(currentPageIndex: Int, totalPageCount: Int)
    }

    private fun getLoadingPagesBitmapFromCache(pageIndex: Int): Bitmap? {
        val key = getCachedKey(pageIndex)
        var bitmap = getLoadingPagesBitmapFromMemory(key)
        if (bitmap == null) {
            bitmap = getLoadingPagesBitmapToDisk(key)
        }
        return bitmap
    }

    private fun getLoadingPagesBitmapFromMemory(key: String): Bitmap? {
        return mLoadingPagesBitmapMemoryCache.get(key)
    }

    private fun getLoadingPagesBitmapToDisk(key: String): Bitmap? {
        try {
            val snapShot = mLoadingPagesBitmapDiskCache.get(key)
            snapShot ?: return null
            val fileInputStream = snapShot.getInputStream(0) as FileInputStream
            val fileDescriptor = fileInputStream.fd
            val options = BitmapFactory.Options()
            val bitmap =
                BitmapFactory.decodeFileDescriptor(fileDescriptor, null, options)

            if (bitmap != null)
                putLoadingPagesBitmapToMemory(key, bitmap)

            return bitmap
        } catch (e: Exception) {
            e.printStackTrace()
            return null
        }
    }

    private fun putLoadingPagesBitmapToCache(pageIndex: Int, bitmap: Bitmap) {
        val key = getCachedKey(pageIndex)
        putLoadingPagesBitmapToMemory(key, bitmap)
        putLoadingPagesBitmapToDisk(key, bitmap)
    }

    private fun putLoadingPagesBitmapToMemory(key: String, bitmap: Bitmap) {
        mLoadingPagesBitmapMemoryCache.put(key, bitmap)
    }

    private fun putLoadingPagesBitmapToDisk(key: String, bitmap: Bitmap) {
        try {
            val edit = mLoadingPagesBitmapDiskCache.edit(key)
            val outputStream = edit.newOutputStream(0)
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, outputStream)
            edit.commit()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun getCachedKey(pageIndex: Int): String {
        val cacheKey = try {
            md5("${mPdfName}_$pageIndex")
        } catch (e: NoSuchAlgorithmException) {
            e.printStackTrace()
            "${mPdfName.hashCode()}_$pageIndex"
        }
        debug("getCachedKey--pageIndex:$pageIndex--cacheKey:$cacheKey")
        return cacheKey
    }

    private fun md5(value: String): String {
        val messageDigest =
            MessageDigest.getInstance("MD5")
        messageDigest.update(value.toByteArray())
        return BigInteger(1, messageDigest.digest()).toString(16)
    }

    fun disableScrollKeepClick() {
        setOnTouchListener(OnTouchListener { v: View?, event: MotionEvent? ->
            when (event!!.getAction()) {
                MotionEvent.ACTION_MOVE, MotionEvent.ACTION_SCROLL, MotionEvent.ACTION_DOWN ->
                    // Block scrolling & drag
                    return@OnTouchListener true

                MotionEvent.ACTION_UP -> {
                    // Allow click/tap to work
                    v!!.performClick()
                    return@OnTouchListener false
                }
            }
            false
        })
    }

}