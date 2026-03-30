package com.macape.r4adio;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;

public class VisualizerView extends View {
    private byte[] mBytes;
    private float[] mPoints;
    private Paint mPaint = new Paint();
    private int mNumColumns = 20; // Number of bars

    public VisualizerView(Context context, AttributeSet attrs) {
        super(context, attrs);
        mBytes = null;
        mPaint.setStrokeWidth(12f);
        mPaint.setAntiAlias(true);
        mPaint.setColor(Color.CYAN); // Style it!
    }

    public void updateVisualizer(byte[] bytes) {
        mBytes = bytes;
        invalidate(); // Redraw the view
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (mBytes == null) return;

        if (mPoints == null || mPoints.length < mBytes.length * 4) {
            mPoints = new float[mBytes.length * 4];
        }

        float width = getWidth();
        float height = getHeight();
        float barWidth = width / mNumColumns;

        for (int i = 0; i < mNumColumns; i++) {
            // Calculate height based on FFT magnitude
            byte rfk = mBytes[i];
            byte ifk = mBytes[i + 1];
            float magnitude = (rfk * rfk + ifk * ifk);
            float dbValue = 75 * (float) Math.log10(magnitude);

            float left = i * barWidth;
            float top = height - dbValue;
            float right = (i + 1) * barWidth - 5; // 5px gap
            float bottom = height;

            canvas.drawRect(left, top, right, bottom, mPaint);
        }
    }
}
