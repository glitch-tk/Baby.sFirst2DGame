package com.example.babysfirst2dgame;

import android.graphics.Canvas;
import android.graphics.Paint;

/**
 * GameObject is a =n abstract class which is the foundation of all world objects in the game.
 */

public abstract class GameObject {
    protected double positionX;
    protected double positionY;
    protected double velocityX;
    protected double velocityY;

    public GameObject(double positionX, double positionY) {
        this.positionX = positionX;
        this.positionY = positionY;
    }

    public abstract void draw(Canvas canvas);

    public abstract void update();
}
