package com.example.babysfirst2dgame.object;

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

    /**
     * isColliding checks if two circle objects are colliding based on their position and radii
     * @param obj1
     * @param obj2
     * @return
     */
    public static boolean isColliding(Circle obj1, Circle obj2) {
        double distance = getDistanceBetweenTwoObjects(obj1, obj2);
        double distanceToCollision = obj1.getRadius() + obj2.getRadius();
        return distance < distanceToCollision;
    }

    private double getRadius() {
        return radius;
    }

    public void draw(Canvas canvas) {
        canvas.drawCircle((float) positionX, (float) positionY,(float) radius, paint);
    }

}
