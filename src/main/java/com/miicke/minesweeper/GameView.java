package com.miicke.minesweeper;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;

public class GameView {

    private final Scene scene;
    private final GridPane grid = new GridPane();
    private final Game game;
    private final static Text playedDuration = new Text("Time:\n00:00");
    private final static Text flagsLegs = new Text("Bombs left:\n" + "0");
    public static Button resetButton;

    public GameView(Game game) {
        this.game = game;

        VBox layout = createLayout();
        this.scene = new Scene(layout, 360, 600);
    }

    public VBox createLayout() {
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
        for (int i = 0; i < Settings.ROWS; i++) {
            for (int j = 0; j < Settings.COLS; j++) {
                Cell cell = new Cell();
                cell.setMinSize(36,36);
                cell.setMaxSize(36,36);
                Game.cells[i][j] = cell; //Add cell to game object
                grid.add(Game.cells[i][j], i, j);

            }
        }
        layout.getChildren().addAll(header, grid);
        return layout;
    }



    public static void updateCurrentTime(int seconds) {
        playedDuration.setText("Time:\n" + String.format("%02d",seconds/60) + ":" + String.format("%02d", seconds%60));
    }

    public static void updateFlagsLeft() {
        flagsLegs.setText("Flags:\n" + String.format("%02d", Settings.BOMBS - Launcher.game.flagsPlaced()));
    }

    public Scene getScene() {
        return scene;
    }

}
