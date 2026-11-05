package com.miicke.minesweeper;

import java.util.Random;

public class Game {
    public Cell[][] cells;
    Random rand = new Random();
    public boolean isPlaying = false;

    public Game(int rows, int columns) {
        cells = new Cell[rows][columns];
    }

    public void placeBombs(int total, Cell clicked) {
        int addedBombs = 0;

        while (addedBombs < total) {
            int randRow = rand.nextInt(0, cells[0].length);
            int randCol = rand.nextInt(0, cells[1].length);
            Cell cell = cells[randRow][randCol];
            if(cell.equals(clicked) || cell.isBomb()) {
                continue;
            }

            cell.placeBomb();
            cell.setText("o");

            addedBombs++;
        }
    }

    public void resetGame() {
        isPlaying = false;
        for (int row = 0; row < cells[0].length; row++) {
            for (int col = 0; col < cells[1].length; col++) {
                cells[row][col].reset();
            }
        }
    }
}
