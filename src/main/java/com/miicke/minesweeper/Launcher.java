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

    public static Button resetButton;

    public static int ROWS = 9;
    public static int COLS = 13;

    @Override
    public void start(Stage stage) {
        game = new Game(ROWS, COLS);

        stage.setTitle("MineSweeper");
        stage.setResizable(false);
        stage.setHeight(600);
        stage.setWidth(360);

        VBox layout = new VBox();
        layout.setAlignment(Pos.TOP_CENTER);
        layout.setStyle("-fx-background-color: #869592");

        HBox header = new HBox();
        header.setAlignment(Pos.CENTER);
        header.setSpacing(20);
        header.setMinHeight(100);

        Text playedDuration = new Text("Time:\n00:00");

        resetButton = new Button("\uD83D\uDE00");

        resetButton.setOnAction(event -> game.resetGame());

        Text bestTime = new Text("Best:\n00:00");

        header.setStyle("-fx-font: normal bold 20px 'Arial' ");
        header.autosize();
        header.getChildren().addAll(playedDuration, resetButton, bestTime);

        grid.setAlignment(Pos.CENTER);

        //Initialize cell grid
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                Cell cell = new Cell();
                cell.setMinSize(32, 32);
                cell.setMaxSize(32, 32);
                game.cells[i][j] = cell; //Add cell to game object
                grid.add(game.cells[i][j], i, j);

            }
        }
        layout.getChildren().addAll(header, grid);

        Scene scene = new Scene(layout);

        stage.setScene(scene);
        stage.show();

    }
}
