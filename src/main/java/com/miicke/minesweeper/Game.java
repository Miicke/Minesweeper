package com.miicke.minesweeper;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Game {
    static public Cell[][] cells;
    Random rand = new Random();
    public boolean isPlaying = false;
    Timer timer = new Timer();
    private int bestTime = 9999;

    public int getBestTime() {
        return bestTime;
    }

    public int flagsPlaced() {
        int flags = 0;
        for (int i = 0; i < Settings.ROWS; i++) {
            for (int j = 0; j < Settings.COLS; j++)
                if(cells[i][j].isFlag())
                    flags++;
        }
        System.out.println("Flags counts" + flags);
        return flags;
    }

    public Game(int rows, int columns) {
        cells = new Cell[rows][columns];
    }

    public void placeBombs(Cell clicked) {
        int addedBombs = 0;

        while (addedBombs < Settings.BOMBS) {
            int randRow = rand.nextInt(0, Settings.ROWS);
            int randCol = rand.nextInt(0, Settings.COLS);

            Cell cell = cells[randRow][randCol];

            if(cell.equals(clicked) || cell.isBomb())
                continue;

            cell.placeBomb();
            addedBombs++;
        }
        Launcher.gameView.updateFlagsLeft();
        timer.start();
    }

    public void resetGame() {
        isPlaying = false;
        for (int i = 0; i < Settings.ROWS; i++) {
            for (int j = 0; j < Settings.COLS; j++) {
                cells[i][j].reset();
            }
        }
        Launcher.gameView.resetButton.setText("\uD83D\uDE00");
        Launcher.gameView.updateCurrentTime(0);
        timer.stop();
    }

    private int[] findCellPos(Cell cell) {
        //return position of cell in 2D array
        for (int i = 0; i < Settings.ROWS; i++) {
            for (int j = 0; j < Settings.COLS; j++) {
                if(cells[i][j] == cell)
                    return new int[] {i, j};
            }
        }
        return null;
    }

    private Cell getCellAtPos(int row, int col) {
        return cells[row][col];
    }

    private List<Cell> getAdjacentCells(Cell cell) {
        int[] cellPos = findCellPos(cell);
        if (cellPos == null)
            return null;
        List<Cell> adjacentCells = new ArrayList<>();
        for (int i = -1; i <= 1; i++) {
            if (cellPos[0] + i < 0 || cellPos[0] + i >= cells.length)
                continue;
            for (int j = -1; j <= 1; j++) {
                if (cellPos[1] + j < 0 || cellPos[1] + j >= cells[0].length)
                    continue;
                if(i == 0 && j == 0)
                    continue;
                adjacentCells.add(getCellAtPos(cellPos[0] + i, cellPos[1] + j));
            }
        }
        if (!adjacentCells.isEmpty())
            return adjacentCells;
        return null;
    }

    public void clearAdjacentCells(Cell cell) {
        if(getAdjacentBombs(cell) > 0)
            return;
        List<Cell> adjacentCells = getAdjacentCells(cell);
        if (adjacentCells == null)
            return;
        int revealedCount = 0;
        for (Cell c : adjacentCells) {
            if (!c.isRevealed())
                revealedCount++;
        }
        if (revealedCount == 0)
            return;

        for(Cell c : adjacentCells) {
            if(c.isRevealed())
                continue;
            c.reveal();
            if(getAdjacentBombs(c) == 0 && getAdjacentFlags(c) == 0) {
                clearAdjacentCells(c);
            }
        }

    }

    public int getAdjacentBombs(Cell cell) {
        int totalBombs = 0;
        int[] cellPos = findCellPos(cell);
        if (cellPos == null)
            return -1;
        for (int i = -1; i <= 1; i++) {
            if (cellPos[0] + i < 0 || cellPos[0] + i >= cells.length)
                continue;
            for (int j = -1; j <= 1; j++) {
                if (cellPos[1] + j < 0 || cellPos[1] + j >= cells[0].length)
                    continue;
                if(i == 0 && j == 0)
                    continue;
                 if (getCellAtPos(cellPos[0] + i, cellPos[1] + j).isBomb())
                     totalBombs++;
            }
        }
        return totalBombs;
    }

    public int getAdjacentFlags(Cell cell) {
        int totalFlags = 0;
        int[] cellPos = findCellPos(cell);
        if(cellPos == null)
            return -1;
        for (int i = -1; i <= 1; i++) {
            if (cellPos[0] + i < 0 || cellPos[0] + i >= cells.length)
                continue;
            for (int j = -1; j <= 1; j++) {
                if (cellPos[1] + j < 0 || cellPos[1] + j >= cells[0].length)
                    continue;
                if(i == 0 && j == 0)
                    continue;
                if (getCellAtPos(cellPos[0] + i, cellPos[1] + j).isFlag())
                    totalFlags++;
            }
        }
        return totalFlags;
    }

    public void gameOver(Cell clickedCell) {
        for (int i = 0; i < Settings.ROWS; i++) {
            for (int j = 0; j < Settings.COLS; j++) {
                clickedCell.setStyle("-fx-background-color: #AA0000;");
                if(cells[i][j].isBomb())
                    cells[i][j].setText("\uD83D\uDCA3");
                cells[i][j].setDisable(true);
            }
        }
        timer.stop();
        Launcher.gameView.resetButton.setText("\uD83D\uDE35");
    }

    public boolean hasClearedBoard() {
        int clearedTiles = 0;
        for (Cell[] cell : cells)
            for(Cell c : cell)
                if (c.isRevealed())
                    clearedTiles++;

        return clearedTiles == (Settings.COLS * Settings.ROWS) - Settings.BOMBS;
    }

    public void win() {
        System.out.println("You won!");
        for (Cell[] cell : cells)
            for(Cell c : cell)
                if(c.isBomb())
                    c.setText("★");
        if(bestTime > timer.getSecondsPassed()) {
            bestTime = timer.getSecondsPassed();
            Launcher.updateTitleScore();
        }
        timer.stop();
    }
}
