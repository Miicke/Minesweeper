package com.miicke.minesweeper;

import javafx.scene.text.Font;

public class Settings {
    public static int SCENE_WIDTH = 400;
    public static int SCENE_HEIGHT = 600;
    public static int BOMBS = 5;
    public static int ROWS = 9;
    public static int COLS = 9;

    public static int cellSize = 40;

    public static Font textFont = Font.loadFont(Settings.class.getResourceAsStream("/fonts/ShareTechMono-Regular.ttf"), 20);
    public static Font gridFont = Font.loadFont(Settings.class.getResourceAsStream("/fonts/ShareTechMono-Regular.ttf"), 16);


    // CSS
    public static String GAME_OVER_BOMB_COLOR = "-fx-background-color: #AA0000;";
    public static String CELL_STYLE_REVEALED = "-fx-background-color: #BBBBBB; -fx-opacity: 1.0; -fx-background-radius: 0;";

    public static String CELL_STYLE_START =
            "-fx-border-color: black;" +
            " -fx-border-width: 1px;" +
            " -fx-border-style: solid;" +
            " -fx-border-radius: 0;" +
            " -fx-background-radius: 0;";

    public static int bestTimeEasy = 9999;
    public static int bestTimeMedium = 9999;
    public static int bestTimeHard = 9999;
}
