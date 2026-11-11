package com.miicke.minesweeper;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Launcher extends Application {

    public static Game game;
    GridPane grid = new GridPane();
    public static Stage primaryStage;
    public static Button resetButton;

    public static int ROWS = 9;
    public static int COLS = 13;

    static Text playedDuration = new Text("Time:\n00:00");
    static Text flagsLegs = new Text("Bombs left:\n" + 40);

    public static void updateCurrentTime(int seconds) {
        playedDuration.setText("Time:\n" + String.format("%02d",seconds/60) + ":" + String.format("%02d", seconds%60));
    }

    public static void updateFlagsLeft() {
        flagsLegs.setText("Flags:\n" + String.format("%02d", game.getTotalBombs() - game.flagsPlaced()));
    }

    public static void updateTitleScore() {
        primaryStage.setTitle("MineSweeper - Best score: " + game.getBestTime());
    }

    @Override
    public void start(Stage stage) {
        primaryStage = stage;
        game = new Game(ROWS, COLS);

        stage.setTitle("MineSweeper");
        stage.setResizable(false);
        stage.setHeight(600);
        stage.setWidth(360);

        VBox layout = new VBox();
        layout.setAlignment(Pos.TOP_CENTER);
        layout.setStyle("-fx-background-color: #46545b");

        HBox header = new HBox();
        header.setAlignment(Pos.CENTER);
        header.setSpacing(20);
        header.setPrefHeight(80);

        resetButton = new Button("\uD83D\uDE00");

        resetButton.setOnAction(event -> game.resetGame());

        header.setStyle("-fx-font: normal bold 20px 'Arial'");
        header.getChildren().addAll(flagsLegs, resetButton, playedDuration);

        grid.setAlignment(Pos.CENTER);
        grid.setStyle("-fx-border-width: 1px;" +
                " -fx-border-style: none;" +
                " -fx-border-radius: 0;" +
                " -fx-background-radius: 0;" +
                " -fx-focus-color: transparent;" +
                " -fx-faint-focus-color: transparent;");

        //Initialize cell grid
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                Cell cell = new Cell();
                cell.setMinSize(36,36);
                cell.setMaxSize(36,36);
                Game.cells[i][j] = cell; //Add cell to game object
                grid.add(Game.cells[i][j], i, j);

            }
        }
        layout.getChildren().addAll(header, grid);

        Scene scene = new Scene(layout);

        stage.setScene(scene);
        stage.show();

    }
}
