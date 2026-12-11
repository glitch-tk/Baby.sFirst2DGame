package com.example.babysfirst2dgame;


import android.graphics.Canvas;
import android.graphics.Paint;

public abstract class Circle extends GameObject {

    protected double radius;
    protected Paint paint;

    /**
     * Circle is an abstract class which implements a draw method from GameObject for drawing
     * the object as a circle
     */
    public Circle(int color, double positionX, double positionY, double radius) {
        super(positionX, positionY);

        this.radius = radius;

        //set colors of circle
        paint = new Paint();
        paint.setColor(color);
    }

    public void draw(Canvas canvas) {
        canvas.drawCircle((float) positionX, (float) positionY,(float) radius, paint);
    }

}
