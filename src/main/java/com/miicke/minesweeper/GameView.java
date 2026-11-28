package com.miicke.minesweeper;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class GameView {

    private final Scene scene;
    private final GridPane grid = new GridPane();
    private final Game game;
    private final Label playedDuration = new Label("Times:\n00:00");
    private final Label flagsLegs = new Label("Bombs:\n0");
    public Button resetButton;

    public GameView(Game game) {
        this.game = game;

        VBox layout = createLayout();
        this.scene = new Scene(layout, 360, 600);

        playedDuration.setMinWidth(110);
        playedDuration.setPrefWidth(110);
        playedDuration.setMaxWidth(110);

        resetButton.setMinWidth(48);
        resetButton.setPrefSize(48,48);
        resetButton.setMaxWidth(48);

        flagsLegs.setMinWidth(110);
        flagsLegs.setPrefWidth(110);
        flagsLegs.setMaxWidth(110);

        playedDuration.setFont(Settings.textFont);
        flagsLegs.setFont(Settings.textFont);
    }

    public VBox createLayout() {
        VBox layout = new VBox();
        layout.setAlignment(Pos.TOP_CENTER);
        layout.setStyle(Settings.BACKGROUND_CSS);

        HBox header = new HBox();
        header.setAlignment(Pos.CENTER);
        header.setSpacing(20);
        header.setPrefHeight(80);

        resetButton = new Button("\uD83D\uDE00");
        resetButton.setOnAction(event -> game.resetGame());
        //header.setStyle("-fx-font: normal bold 20px 'Arial'");
        header.getChildren().addAll(flagsLegs, resetButton, playedDuration);

        grid.setAlignment(Pos.CENTER);
        grid.setStyle(" -fx-focus-color: transparent; -fx-faint-focus-color: transparent;");

        //Initialize cell grid
        for (int i = 0; i < Settings.ROWS; i++) {
            for (int j = 0; j < Settings.COLS; j++) {
                Cell cell = new Cell();
                cell.setMinSize(36,36);
                cell.setMaxSize(36,36);
                game.cells[i][j] = cell; //Add cell to game object
                grid.add(game.cells[i][j], i, j);

            }
        }
        layout.getChildren().addAll(header, grid);
        return layout;
    }



    public void updateCurrentTime(int seconds) {
        playedDuration.setText("Time:\n" + String.format("%02d",seconds/60) + ":" + String.format("%02d", seconds%60));
    }

    public void updateFlagsLeft() {
        flagsLegs.setText("Bombs:\n" + String.format("%02d", Settings.BOMBS - Launcher.game.flagsPlaced()));
    }

    public void setFlagsZero() {
        flagsLegs.setText("Bombs:\n00");

    }

    public Scene getScene() {
        return scene;
    }

}
