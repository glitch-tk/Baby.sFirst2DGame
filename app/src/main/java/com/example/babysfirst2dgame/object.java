package com.example.babysfirst2dgame;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;

import androidx.core.content.ContextCompat;

public class object {
    public abstract static class Circle extends GameObject {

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

    /**
     * Enemy is a character which always moves in the direction of the player.
     * The Enemy class is an extension of a Circle which is an extension of a GameObject.
     */
    static class Enemy extends Circle {

        private static final double SPEED_PIXELS_PER_SECOND = Player.SPEED_PIXELS_PER_SECOND - 50;
        private static final double MAX_SPEED = SPEED_PIXELS_PER_SECOND / GameLoop.MAX_UPS;
        private static final double SPAWNS_PER_MINUTE = 20;
        private static final double SPAWNS_PER_SECOND = SPAWNS_PER_MINUTE / 60.0;
        private static final double UPDATES_PER_SPAWN = GameLoop.MAX_UPS / SPAWNS_PER_SECOND;
        private static double updatesUntilNextSpawn = UPDATES_PER_SPAWN;

        private final Player player;

        public Enemy (Context context, Player player, double positionX, double positionY, double radius){
            super(ContextCompat.getColor(context,R.color.enemy), positionX, positionY, radius);
            this.player = player;
        }

        public Enemy(Context context, Player player) {
            super(ContextCompat.getColor(context,R.color.enemy),
                    Math.random()*1000,
                    Math.random()*1000,
                    30);
            this.player = player;

        }


        /**
         * readyToSpawn checks if a new enemy should spawn according to the decided number of spawns per minute
         * (see SPAWNS_PER_MINUTE at top)
         * @return
         */
        public static boolean readyToSpawn() {
           if (updatesUntilNextSpawn<= 0) {
               updatesUntilNextSpawn += UPDATES_PER_SPAWN;
               return true;
           } else {
               updatesUntilNextSpawn --;
               return false;
           }
        }

        @Override
        public void update() {
            /**
             * Update velocity of the enemy so that the velocity is in the direction of the player
            */

            //Calculate vector from enemy to player (in x and y)
            double distanceToPlayerX = player.getPositionX() - positionX;
            double distanceToPlayerY = player.getPositionY() - positionY;

            //Calculate (absolute) distance between enemy (this) and player
            double distanceToPlayer = GameObject.getDistanceBetweenTwoObjects(player, this);

            //Calculate direction from enemy to player
            double directionX = distanceToPlayerX/distanceToPlayer;
            double directionY = distanceToPlayerY/distanceToPlayer;

            //Set velocity in the direction of the player
            if(distanceToPlayer > 0) {
                velocityX = directionX*MAX_SPEED;
                velocityY = directionY*MAX_SPEED;
            } else {
                velocityX = 0;
                velocityY = 0;
            }

            //Update the position of the enemy
            positionX += velocityX;
            positionY += velocityY;
        }
    }

    /**
     * GameObject is a =n abstract class which is the foundation of all world objects in the game.
     */

    public abstract static class GameObject {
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

        protected double getPositionX() {
            return positionX;
        }

        protected double getPositionY() {
            return positionY;
        }

        protected static double getDistanceBetweenTwoObjects(GameObject obj1, GameObject obj2) {
            return Math.sqrt(
                    Math.pow(obj2.getPositionX() - obj1.getPositionX(), 2) +
                            Math.pow(obj2.getPositionY() - obj1.getPositionY(), 2)
            );
        }
    }

    public static class Joystick {

        private final Paint outerCirclePaint;
        private final Paint innerCirclePaint;
        private final int innerCircleRadius;
        private final int outerCircleRadius;
        private int innerCircleCenterPositionY;
        private int innerCircleCenterPositionX;
        private final int outerCircleCenterPositionY;
        private final int outerCircleCenterPositionX;
        private double joystickCenterToTouchDistance;
        private boolean isPressed;
        private static double actuatorX;
        private static double actuatorY;

        public Joystick(int centerPositionX, int centerPositionY, int outerCircleRadius, int innerCircleRadius) {
            // Outer and Inner circle make up the joystick
            outerCircleCenterPositionX = centerPositionX;
            outerCircleCenterPositionY = centerPositionY;
            innerCircleCenterPositionX = centerPositionX;
            innerCircleCenterPositionY = centerPositionY;

            //radii of circles
            this.outerCircleRadius = outerCircleRadius;
            this.innerCircleRadius = innerCircleRadius;

            //paint of circles
            outerCirclePaint = new Paint();
            outerCirclePaint.setColor(Color.GRAY);
            outerCirclePaint.setStyle(Paint.Style.FILL_AND_STROKE);
            innerCirclePaint = new Paint();
            innerCirclePaint.setColor(Color.MAGENTA);
            innerCirclePaint.setStyle(Paint.Style.FILL_AND_STROKE);
        }

        public void draw(Canvas canvas) {
            canvas.drawCircle(outerCircleCenterPositionX, outerCircleCenterPositionY, outerCircleRadius, outerCirclePaint);
            canvas.drawCircle(innerCircleCenterPositionX, innerCircleCenterPositionY, innerCircleRadius, innerCirclePaint);
        }

        public void update() {
            updateInnerCirclePosition();
        }

        private void updateInnerCirclePosition() {
            innerCircleCenterPositionX = (int) (outerCircleCenterPositionX + actuatorX*outerCircleRadius);
            innerCircleCenterPositionY = (int) (outerCircleCenterPositionY + actuatorY*outerCircleRadius);
        }

        public boolean isPressed(double touchPositionX, double touchPositionY) {
            joystickCenterToTouchDistance = Math.sqrt(
                    Math.pow(outerCircleCenterPositionX - touchPositionX, 2) +
                    Math.pow(outerCircleCenterPositionY - touchPositionY, 2)
            );
            return joystickCenterToTouchDistance < outerCircleRadius;
        }

        public void setIsPressed(boolean isPressed) {
            this.isPressed = isPressed;
        }

        public boolean getIsPressed() {
            return isPressed;
        }

        public void setActuator(double touchPositionX, double touchPositionY) {
            double deltaX = touchPositionX - outerCircleCenterPositionX;
            double deltaY = touchPositionY - outerCircleCenterPositionY;
            double deltaDistance = Math.sqrt(
                    Math.pow(deltaX, 2) + Math.pow(deltaY, 2)
            );

            if (deltaDistance < outerCircleRadius) {
                actuatorX = deltaX/outerCircleRadius;
                actuatorY = deltaY/outerCircleRadius;
            } else{
                actuatorX = deltaX/deltaDistance;
                actuatorY = deltaY/deltaDistance;
            }
        }

        public void resetActuator() {
            actuatorX = 0.0;
            actuatorY = 0.0;
        }

        public static double getActuatorX() {
            return actuatorX;
        }

        public static double getActuatorY() {
            return actuatorY;
        }
    }

    /**
     * Player is the main character of the game, which the user can control with a touch joystick.
     * The player class is an extension of a Circle which is an extension of a GameObject.
     */
    public static class Player extends Circle {
        public static final double SPEED_PIXELS_PER_SECOND = 420.420;
        private static final double MAX_SPEED = SPEED_PIXELS_PER_SECOND / GameLoop.MAX_UPS;

        public Player(Context context, double positionX, double positionY, double radius){
            super(ContextCompat.getColor(context,R.color.player), positionX, positionY, radius);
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
}
