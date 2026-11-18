package com.miicke.minesweeper;

import javafx.application.Application;
import javafx.stage.Stage;

public class Launcher extends Application {

    public static Game game;
    public static Stage primaryStage;
    public static GameView gameView;

    public static void updateTitleScore() {
        primaryStage.setTitle("MineSweeper - Best score: " + game.getBestTime());
    }

    @Override
    public void start(Stage stage) {
        primaryStage = stage;
        game = new Game(Settings.ROWS, Settings.COLS);
        gameView = new GameView(game);

        stage.setScene(gameView.getScene());
        stage.show();

    }
}
