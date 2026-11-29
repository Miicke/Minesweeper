package com.miicke.minesweeper;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class GameView {

    private final Scene scene;
    private final GridPane grid = new GridPane();
    private final Game game;
    private final Label playedDuration = new Label("Times:\n00:00");
    private final Label flagsLegs = new Label("Bombs:\n00");

    private final ChoiceBox<Game.Difficulty> difficultyChoice = new ChoiceBox<>();
    public Button resetButton;

    public GameView(Game game, Game.Difficulty difficulty) {
        this.game = game;

        VBox layout = createLayout(difficulty);
        this.scene = new Scene(layout, Settings.SCENE_WIDTH, Settings.SCENE_HEIGHT);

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
        Launcher.updateTitleScore(difficulty);
    }

    public VBox createLayout(Game.Difficulty difficulty) {
        VBox layout = new VBox();
        layout.setAlignment(Pos.TOP_CENTER);
        layout.setStyle(Settings.BACKGROUND_CSS);
        layout.setSpacing(10);

        HBox header = new HBox();
        header.setAlignment(Pos.CENTER);
        header.setSpacing(10);
        header.setPrefHeight(80);

        resetButton = new Button("\uD83D\uDE00");
        resetButton.setOnAction(event -> game.resetGame());
        header.getChildren().addAll(flagsLegs, resetButton, playedDuration);

        grid.setAlignment(Pos.CENTER);
        grid.setStyle(" -fx-focus-color: transparent; -fx-faint-focus-color: transparent;");

        //Initialize cell grid
        for (int i = 0; i < Settings.ROWS; i++) {
            for (int j = 0; j < Settings.COLS; j++) {
                Cell cell = new Cell();
                cell.setMinSize(Settings.cellSize,Settings.cellSize);
                cell.setMaxSize(Settings.cellSize,Settings.cellSize);
                game.cells[i][j] = cell; //Add cell to game object
                grid.add(game.cells[i][j], i, j);

            }
        }

        difficultyChoice.setMinSize(120, 30);
        difficultyChoice.getItems().addAll(Game.Difficulty.values());
        difficultyChoice.setValue(difficulty);
        difficultyChoice.setOnAction(e -> Launcher.game.setDifficulty(difficultyChoice.getValue()));
        difficultyChoice.setTooltip(new Tooltip("""
                Easy: 9x9 with 10 bombs
                Medium: 14x14 with 25 bombs
                Hard: 14x20 with 56 bombs"""));

        layout.getChildren().addAll(header, grid, difficultyChoice);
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
