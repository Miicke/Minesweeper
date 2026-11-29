package com.miicke.minesweeper;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
import javafx.scene.control.Tooltip;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;

import java.util.Objects;

public class GameView {

    private final Scene scene;
    private final GridPane grid = new GridPane();
    private final Game game;
    private final Label playedDuration = new Label("Times:\n00:00");
    private final Label flagsLeft = new Label("Bombs:\n00");

    private final ImageView resetButtonImageView = new ImageView();
    private final Image smileyAliveSprite = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/sprites/smiley_alive.png")));
    private final Image smileyDeadSprite = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/sprites/smiley_unalived.png")));
    private final Image smileyWonSprite = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/sprites/smiley_won.png")));

    private final Image backgroundSprite = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/sprites/background.png")));
    private final BackgroundImage backgroundImage = new BackgroundImage(backgroundSprite, null, null, null, null);

    private final ChoiceBox<Game.Difficulty> difficultyChoice = new ChoiceBox<>();
    public Button resetButton;

    public GameView(Game game, Game.Difficulty difficulty) {
        this.game = game;

        VBox layout = createLayout(difficulty);
        this.scene = new Scene(layout, Settings.SCENE_WIDTH, Settings.SCENE_HEIGHT);


        resetButton.setPrefSize(70,52);

        flagsLeft.setStyle("-fx-text-fill: white");
        playedDuration.setStyle("-fx-text-fill: white");

        playedDuration.setFont(Settings.textFont);
        flagsLeft.setFont(Settings.textFont);
        Launcher.updateTitleScore(difficulty);
    }

    public VBox createLayout(Game.Difficulty difficulty) {
        VBox layout = new VBox();
        layout.setAlignment(Pos.TOP_CENTER);
        layout.setSpacing(10);
        layout.setBackground(new Background(backgroundImage));

        HBox header = new HBox();
        header.setAlignment(Pos.CENTER);
        header.setSpacing(40);
        header.setPrefHeight(80);

        resetButton = new Button("", resetButtonImageView);
        resetButtonImageView.setImage(smileyAliveSprite);
        resetButton.setOnAction(event -> game.resetGame());
        header.getChildren().addAll(flagsLeft, resetButton, playedDuration);

        grid.setAlignment(Pos.CENTER);
        grid.setStyle(" -fx-focus-color: transparent; -fx-faint-focus-color: transparent;");

        for (int i = 0; i < Settings.ROWS; i++) {
            for (int j = 0; j < Settings.COLS; j++) {
                Cell cell = new Cell();
                cell.setMinSize(Settings.cellSize,Settings.cellSize);
                cell.setMaxSize(Settings.cellSize,Settings.cellSize);
                game.cells[i][j] = cell;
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
        flagsLeft.setText("Bombs:\n" + String.format("%02d", Settings.BOMBS - Launcher.game.flagsPlaced()));
    }

    public void setFlagsZero() {
        flagsLeft.setText("Bombs:\n00");
    }

    public Scene getScene() {
        return scene;
    }

    public void setRestartButtonAlive() {
        resetButtonImageView.setImage(smileyAliveSprite);
    }

    public void setRestartButtonDead() {
        resetButtonImageView.setImage(smileyDeadSprite);
    }

    public void setRestartButtonWon() {
        resetButtonImageView.setImage(smileyWonSprite);
    }
}
