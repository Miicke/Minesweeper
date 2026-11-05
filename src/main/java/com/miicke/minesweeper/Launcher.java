package com.miicke.minesweeper;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Launcher extends Application {

    @Override
    public void start(Stage stage) {
        stage.setTitle("MineSweeper");
        stage.setResizable(false);
        stage.setHeight(600);
        stage.setWidth(400);

        VBox layout = new VBox();
        layout.setAlignment(Pos.TOP_CENTER);

        HBox header = new HBox();
        header.setAlignment(Pos.TOP_CENTER);
        header.setMinHeight(100);
        header.setStyle("-fx-background-color: #aaaaaa");


        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(0);
        grid.setVgap(0);

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                Button cell = new Button();
                cell.setPrefSize(32, 32);
                grid.add(cell, i, j);
            }
        }
        grid.setStyle("-fx-background-color: #030303;");
        layout.getChildren().addAll(header, grid);

        Scene scene = new Scene(layout);

        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
