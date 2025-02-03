package com.luta.trees.utils;

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.media.MediaFormat;
import android.media.MediaMuxer;
import android.util.Log;
import java.io.IOException;
import java.nio.ByteBuffer;

public class VideoCompressor {

    public static boolean compressVideo(String inputFilePath, String outputFilePath) throws IOException {
        MediaExtractor extractor = new MediaExtractor();
        extractor.setDataSource(inputFilePath);

        int videoTrackIndex = selectVideoTrack(extractor);
        extractor.selectTrack(videoTrackIndex);

        MediaFormat format = extractor.getTrackFormat(videoTrackIndex);
        int width = format.getInteger(MediaFormat.KEY_WIDTH);
        int height = format.getInteger(MediaFormat.KEY_HEIGHT);

        MediaCodec encoder = MediaCodec.createEncoderByType("video/avc");
        MediaFormat encoderFormat = MediaFormat.createVideoFormat("video/avc", width, height);
        encoderFormat.setInteger(MediaFormat.KEY_BIT_RATE, 1000000);  // Adjust bit rate as needed
        encoderFormat.setInteger(MediaFormat.KEY_FRAME_RATE, 30);  // Adjust frame rate as needed
        encoderFormat.setInteger(MediaFormat.KEY_I_FRAME_INTERVAL, 5); // Key frame interval (GOP size)

        encoder.configure(encoderFormat, null, null, MediaCodec.CONFIGURE_FLAG_ENCODE);
        encoder.start();

        MediaMuxer muxer = new MediaMuxer(outputFilePath, MediaMuxer.OutputFormat.MUXER_OUTPUT_MPEG_4);

        int outputVideoTrack = muxer.addTrack(encoder.getOutputFormat());
        muxer.start();

        ByteBuffer inputBuffer = ByteBuffer.allocate(1024 * 1024); // Input buffer for video data
        ByteBuffer outputBuffer = ByteBuffer.allocate(1024 * 1024); // Output buffer for encoded video

        MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
        boolean isExtracting = true;

        while (isExtracting) {
            int inputIndex = encoder.dequeueInputBuffer(-1);
            if (inputIndex >= 0) {
                int sampleSize = extractor.readSampleData(inputBuffer, 0);
                if (sampleSize < 0) {
                    encoder.queueInputBuffer(inputIndex, 0, 0, 0, MediaCodec.BUFFER_FLAG_END_OF_STREAM);
                    isExtracting = false;
                } else {
                    encoder.queueInputBuffer(inputIndex, 0, sampleSize, extractor.getSampleTime(), 0);
                    extractor.advance();
                }
            }

            int outputIndex = encoder.dequeueOutputBuffer(bufferInfo, 0);
            if (outputIndex >= 0) {
                outputBuffer.clear();
                encoder.getOutputBuffer(outputIndex).get(outputBuffer.array(), 0, bufferInfo.size);
                muxer.writeSampleData(outputVideoTrack, outputBuffer, bufferInfo);
                encoder.releaseOutputBuffer(outputIndex, false);
            }
        }

        muxer.stop();
        muxer.release();
        encoder.stop();
        encoder.release();
        extractor.release();

        return true;
    }

    private static int selectVideoTrack(MediaExtractor extractor) {
        for (int i = 0; i < extractor.getTrackCount(); i++) {
            MediaFormat format = extractor.getTrackFormat(i);
            String mime = format.getString(MediaFormat.KEY_MIME);
            if (mime.startsWith("video/")) {
                return i;
            }
        }
        return -1; // No video track found
    }
}