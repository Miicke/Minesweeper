package com.miicke.minesweeper;

public class Timer {

    public int secondsPassed = 0;

    public int getSecondsPassed() {
        return secondsPassed;
    }
    Runnable task = () -> {
        try {
            while(!Thread.currentThread().isInterrupted()) {
                System.out.println("seconds passed: " + secondsPassed);
                Thread.sleep(1000);
                secondsPassed++;
                Launcher.updateCurrentTime(secondsPassed);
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
        if(thread.isAlive())
            thread.interrupt();
    }

}
