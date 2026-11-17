package com.example.babysfirst2dgame;

import android.graphics.Canvas;
import android.view.Surface;
import android.view.SurfaceHolder;

class GameLoop extends Thread{
    private Game game;
    private boolean isRunning = false;
    private SurfaceHolder surfaceHolder;

    public GameLoop(Game game, SurfaceHolder surfaceHolder) {
        this.game = game;
        this.surfaceHolder = surfaceHolder;
    }

    public double getAverageUPS() {
        return 0;
    }

    public double getAverageFPS() {
        return 0;
    }

    public void startLoop() {
        isRunning = true;
        start();
    }

    @Override
    public void run() {
        super.run();

        // Game Loop
        Canvas canvas = null;
        while(isRunning) {

            //try to update and render game
            try {
                canvas = surfaceHolder.lockCanvas();
                synchronized (surfaceHolder) {
                    // IMPORTANT: Check if canvas is null before calling draw
                    if (canvas != null) {
                        game.update();
                        game.draw(canvas);
                    }
                }
            } catch (IllegalArgumentException e){
                e.printStackTrace();
            } finally {
                // Unlock the canvas to show the drawing on screen
                if (canvas != null) {
                    try {
                        surfaceHolder.unlockCanvasAndPost(canvas);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }

            //pause game loop to not exceed target UPS

            //skip frames to keep up with the target UPS

            //calculate average UPS and FPS
        }
    }
}
