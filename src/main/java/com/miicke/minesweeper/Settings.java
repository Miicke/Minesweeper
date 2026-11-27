package com.miicke.minesweeper;

import javafx.scene.text.Font;

public class Settings {
    public static int BOMBS = 20;
    public static int ROWS = 9;
    public static int COLS = 13;

    public static Font textFont = Font.loadFont(Settings.class.getResourceAsStream("/fonts/ShareTechMono-Regular.ttf"), 20);
}
