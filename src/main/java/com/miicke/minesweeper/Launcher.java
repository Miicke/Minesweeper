package com.miicke.minesweeper;

import javafx.application.Application;
import javafx.stage.Stage;

public class Launcher extends Application {

    public static Game game;
    public static Stage primaryStage;
    public static GameView gameView;

    public static void updateTitleScore(Game.Difficulty difficulty) {
        int bestTime = 9999;
        switch (difficulty) {
            case EASY -> bestTime = Settings.bestTimeEasy;
            case MEDIUM -> bestTime = Settings.bestTimeMedium;
            case HARD -> bestTime = Settings.bestTimeHard;
        }
        if (bestTime != 9999)
            primaryStage.setTitle("MineSweeper - Best score: " + bestTime);
        else
            primaryStage.setTitle("MineSweeper");
    }

    @Override
    public void start(Stage stage) {
        primaryStage = stage;
        game = new Game(Settings.ROWS, Settings.COLS, Game.Difficulty.EASY);
        game.setDifficulty(Game.Difficulty.EASY);
        updateTitleScore(Game.Difficulty.EASY);
        stage.setScene(gameView.getScene());
        stage.show();
    }

}
