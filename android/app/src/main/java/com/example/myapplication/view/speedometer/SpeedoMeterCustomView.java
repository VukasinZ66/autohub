package com.example.myapplication.view.speedometer;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.Nullable;

public class SpeedoMeterCustomView extends View {

    private Paint arcPaint;
    private Paint needlePaint;
    private Paint textPaint;
    private  Paint tickPaint;
    private float speed = 0;
    private float maxSpeed = 240;

    public SpeedoMeterCustomView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);

        arcPaint = new Paint();
        arcPaint.setStyle(Paint.Style.STROKE);
        arcPaint.setStrokeWidth(20);
        arcPaint.setAntiAlias(true);
        arcPaint.setColor(Color.parseColor("#E8E8FD"));

        tickPaint = new Paint();
        tickPaint.setStrokeWidth(5);
        tickPaint.setColor(Color.WHITE);
        tickPaint.setAntiAlias(true);

        textPaint = new Paint();
        textPaint.setTextSize(40);
        textPaint.setColor(Color.WHITE);
        textPaint.setTextAlign(Paint.Align.CENTER);
        textPaint.setAntiAlias(true);

        needlePaint = new Paint();
        needlePaint.setStrokeWidth(10);
        needlePaint.setColor(Color.parseColor("#040478"));
        needlePaint.setAntiAlias(true);
    }
    @Override
    protected void onDraw(Canvas canvas) {

        int width = getWidth();
        int height = getHeight();

        int centerX = width / 2;
        int centerY = height / 2;

        int radius = Math.min(width, height) / 2 - 50;

        RectF rect = new RectF(
                centerX - radius,
                centerY - radius,
                centerX + radius,
                centerY + radius
        );

        // luk glavniiii
        canvas.drawArc(rect, 135, 270, false, arcPaint);

        // crtanje crtica i brojeva
        for (int i = 0; i <= maxSpeed; i += 20) {

            float angle = 135 + (i / maxSpeed) * 270;

            float startX = (float) (centerX + (radius - 20) * Math.cos(Math.toRadians(angle)));
            float startY = (float) (centerY + (radius - 20) * Math.sin(Math.toRadians(angle)));

            float stopX = (float) (centerX + radius * Math.cos(Math.toRadians(angle)));
            float stopY = (float) (centerY + radius * Math.sin(Math.toRadians(angle)));

            canvas.drawLine(startX, startY, stopX, stopY, tickPaint);

            float textX = (float) (centerX + (radius - 60) * Math.cos(Math.toRadians(angle)));
            float textY = (float) (centerY + (radius - 60) * Math.sin(Math.toRadians(angle)));

            canvas.drawText(String.valueOf(i), textX, textY, textPaint);
        }
        // kazaljka ovde
        float needleAngle = 135 + (speed / maxSpeed) * 270;

        float needleX = (float) (centerX + (radius - 80) * Math.cos(Math.toRadians(needleAngle)));
        float needleY = (float) (centerY + (radius - 80) * Math.sin(Math.toRadians(needleAngle)));

        canvas.drawLine(centerX, centerY, needleX, needleY, needlePaint);
    }

    public void setSpeed(float speed) {
        this.speed = speed;
        invalidate();
    }
}




