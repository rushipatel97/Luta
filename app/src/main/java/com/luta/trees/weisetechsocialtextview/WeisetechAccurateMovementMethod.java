package com.luta.trees.weisetechsocialtextview;
import android.graphics.RectF;
import android.text.Layout;
import android.text.Selection;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.view.MotionEvent;
import android.widget.TextView;

public class WeisetechAccurateMovementMethod extends LinkMovementMethod {
    private static WeisetechAccurateMovementMethod instance;
    private final RectF touchBounds = new RectF();
    private WeisetechTouchableSpan pressedSpan;


    public static synchronized WeisetechAccurateMovementMethod getInstance() {
        if (instance == null) {
            instance = new WeisetechAccurateMovementMethod();
        }
        return instance;
    }

    @Override
    public boolean onTouchEvent(TextView widget, Spannable buffer, MotionEvent event) {
        switch (event.getAction()) {
            case MotionEvent.ACTION_DOWN:
                pressedSpan = getTouchedSpan(widget, buffer, event);
                if (pressedSpan != null) {
                    pressedSpan.setPressed(true);
                    Selection.setSelection(buffer, buffer.getSpanStart(pressedSpan), buffer.getSpanEnd(pressedSpan));
                }
                break;

            case MotionEvent.ACTION_MOVE:
                WeisetechTouchableSpan pressedSpan2 = getTouchedSpan(widget, buffer, event);
                if (pressedSpan != null && pressedSpan2 != pressedSpan) {
                    pressedSpan.setPressed(false);
                    pressedSpan = null;
                    Selection.removeSelection(buffer);
                }
                break;

            default:
                if (pressedSpan != null) {
                    pressedSpan.setPressed(false);
                    super.onTouchEvent(widget, buffer, event);
                }
                pressedSpan = null;
                Selection.removeSelection(buffer);
                break;
        }
        return true;
    }

    private WeisetechTouchableSpan getTouchedSpan(TextView tv, Spannable span, MotionEvent e) {
        // Find the location in which the touch was made
        int x = (int)e.getX();
        int y = (int)e.getY();

        // Ignore padding
        x -= tv.getTotalPaddingLeft();
        y -= tv.getTotalPaddingTop();

        // Account for scrollable text
        x += tv.getScrollX();
        y += tv.getScrollY();

        final Layout layout = tv.getLayout();
        final int touchedLine = layout.getLineForVertical(y);
        final int touchOffset = layout.getOffsetForHorizontal(touchedLine, x);

        // Set bounds of the touched line
        touchBounds.left = layout.getLineLeft(touchedLine);
        touchBounds.top = layout.getLineTop(touchedLine);
        touchBounds.right = layout.getLineRight(touchedLine);
        touchBounds.bottom = layout.getLineBottom(touchedLine);

        // Ensure the span falls within the bounds of the touch
        WeisetechTouchableSpan touchSpan = null;
        if (touchBounds.contains(x, y)) {
            // Find clickable spans that lie under the touched area
            WeisetechTouchableSpan[] spans = span.getSpans(touchOffset, touchOffset, WeisetechTouchableSpan.class);
            touchSpan = (spans.length > 0) ? spans[0] : null;
        }

        return touchSpan;
    }
}