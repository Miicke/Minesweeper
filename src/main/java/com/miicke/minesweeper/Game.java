package com.miicke.minesweeper;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Game {
    public Cell[][] cells;
    private final Random rand = new Random();
    public boolean isPlaying = false;
    private boolean gameOver = false;
    private boolean hasWon = false;
    private final Timer timer = new Timer();
    private Difficulty difficulty;

    public int getBestTime(Difficulty difficulty) {
        switch(difficulty) {
            case EASY -> {
                return Settings.bestTimeEasy;
            }
            case MEDIUM -> {
                return Settings.bestTimeMedium;
            }
            case HARD -> {
                return Settings.bestTimeHard;
            }
            default -> {
                return 9999;
            }
        }
    }

    public void setBestTime(Difficulty difficulty, int time) {
        switch(difficulty) {
            case EASY ->  Settings.bestTimeEasy = time;
            case MEDIUM -> Settings.bestTimeMedium = time;
            case HARD -> Settings.bestTimeHard = time;
        }
        Launcher.updateTitleScore(difficulty);
    }


    public int flagsPlaced() {
        int flags = 0;
        for (int i = 0; i < Settings.ROWS; i++) {
            for (int j = 0; j < Settings.COLS; j++)
                if(cells[i][j].isFlag())
                    flags++;
        }
        return flags;
    }

    public Game(int rows, int columns, Difficulty difficulty) {
        cells = new Cell[rows][columns];
        setDifficulty(difficulty);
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
        Launcher.gameView.setRestartButtonAlive();
        Launcher.gameView.updateCurrentTime(0);
        gameOver = false;
        hasWon = false;
        timer.stop();
    }

    private int[] findCellPos(Cell cell) {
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
                if (cellPos[1] + j < 0 || cellPos[1] + j >= cells[0].length || (i == 0 && j == 0))
                    continue;
                adjacentCells.add(getCellAtPos(cellPos[0] + i, cellPos[1] + j));
            }
        }
        if (!adjacentCells.isEmpty())
            return adjacentCells;
        return null;
    }

    public void clearAdjacentCells(Cell cell) {
        if(getAdjacentBombsCount(cell) > 0)
            return;
        List<Cell> adjacentCells = getAdjacentCells(cell);
        if (adjacentCells == null)
            return;

        for(Cell c : adjacentCells) {
            if(c.isRevealed())
                continue;
            c.reveal();
            if(getAdjacentBombsCount(c) == 0 && getAdjacentFlags(c) == 0) {
                clearAdjacentCells(c);
            }
        }

    }

    public int getAdjacentBombsCount(Cell cell) {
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
        gameOver = true;
        for (int i = 0; i < Settings.ROWS; i++) {
            for (int j = 0; j < Settings.COLS; j++) {
                clickedCell.setStyle(Settings.GAME_OVER_BOMB_COLOR);
                if(cells[i][j].isBomb())
                    cells[i][j].setExplodeSprite();
            }
        }
        timer.stop();
        Launcher.gameView.setRestartButtonDead();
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
        hasWon = true;
        for (Cell[] cell : cells)
            for(Cell c : cell)
                if(c.isBomb()){
                    c.setBombSprite();
                }
        if(getBestTime(difficulty) > timer.getSecondsPassed()) {
            setBestTime(difficulty, timer.getSecondsPassed());
        }
        Launcher.gameView.setFlagsZero();
        Launcher.gameView.setRestartButtonWon();
        timer.stop();
    }

    public void setDifficulty(Difficulty difficulty) {
        this.difficulty = difficulty;
        switch(difficulty) {
            case EASY:
                Settings.ROWS = 9;
                Settings.COLS = 9;
                Settings.BOMBS = (int) (Settings.COLS * Settings.ROWS * .09);
                break;
            case MEDIUM:
                Settings.ROWS = 14;
                Settings.COLS = 14;
                Settings.BOMBS = (int) (Settings.COLS * Settings.ROWS * .13);
                break;
            case HARD:
                Settings.ROWS = 14;
                Settings.COLS = 20;
                Settings.BOMBS = (int) (Settings.COLS * Settings.ROWS * .2);
                break;
        }

        Settings.SCENE_WIDTH = Settings.ROWS * Settings.cellSize + 50;
        Settings.SCENE_HEIGHT = Settings.COLS * Settings.cellSize + 140;

        cells = new Cell[Settings.ROWS][Settings.COLS];
        Launcher.gameView = new GameView(this, difficulty);
        Launcher.primaryStage.setScene(Launcher.gameView.getScene());
        Launcher.updateTitleScore(difficulty);
        resetGame();
    }

    public boolean isHasWon() {
        return hasWon;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public enum Difficulty {
        EASY, MEDIUM, HARD
    }
}
