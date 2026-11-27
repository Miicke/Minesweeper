package com.miicke.minesweeper;

import javafx.application.Platform;

public class Timer {

    private int secondsPassed = 0;

    public int getSecondsPassed() {
        return secondsPassed;
    }
    Runnable task = () -> {
        try {
            while(!Thread.currentThread().isInterrupted()) {
                Thread.sleep(1000);
                Platform.runLater(() -> Launcher.gameView.updateCurrentTime(secondsPassed++));
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    };

    Thread thread;

    public void start() {
        thread = new Thread(task);
        secondsPassed = 0;
        thread.start();
    }

    public void stop() {
        if (thread == null)
            return;
        if(thread.isAlive())
            thread.interrupt();
    }

}
