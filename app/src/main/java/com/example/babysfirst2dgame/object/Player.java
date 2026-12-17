package com.example.babysfirst2dgame.object;

import android.content.Context;

import androidx.core.content.ContextCompat;

import com.example.babysfirst2dgame.GameLoop;
import com.example.babysfirst2dgame.R;

/**
 * Player is the main character of the game, which the user can control with a touch joystick.
 * The player class is an extension of a Circle which is an extension of a GameObject.
 */
public class Player extends Circle {
    public static final double SPEED_PIXELS_PER_SECOND = 420.420;
    private static final double MAX_SPEED = SPEED_PIXELS_PER_SECOND / GameLoop.MAX_UPS;

    public Player(Context context, double positionX, double positionY, double radius){
        super(ContextCompat.getColor(context, R.color.player), positionX, positionY, radius);
    }


    public void update() {
        //Update velocity based on actuator of joystick
        velocityX = Joystick.getActuatorX()*MAX_SPEED;
        velocityY = Joystick.getActuatorY()*MAX_SPEED;

        //Update position
        positionX += velocityX;
        positionY += velocityY;
    }

    public void setPosition(double x, double y) {
        this.positionX = x;
        this.positionY = y;
    }
}
