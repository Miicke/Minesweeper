package com.miicke.minesweeper;

import java.util.ArrayList;
import java.util.List;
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
            int randRow = rand.nextInt(0, cells.length);
            int randCol = rand.nextInt(0, cells[0].length);

            Cell cell = cells[randRow][randCol];
            if(cell.equals(clicked) || cell.isBomb()) {
                continue;
            }

            cell.placeBomb();
            //cell.setText("o");

            addedBombs++;
        }
    }

    public void resetGame() {
        isPlaying = false;
        for (Cell[] cell : cells) {
            for (int col = 0; col < cells[0].length; col++) {
                cell[col].reset();
            }
        }
    }

    public int[] findCellPos(Cell cell) {
        //return position of cell in 2D array
        for (int i = 0; i < cells.length; i++) {
            for (int j = 0; j < cells[0].length; j++) {
                if(cells[i][j] == cell)
                    return new int[] {i, j};
            }
        }
        return null;
    }

    public Cell getCellAtPos(int row, int col) {
        return cells[row][col];
    }

    public List<Cell> getAdjacentCells(Cell cell) {
        int[] cellPos = findCellPos(cell);
        List<Cell> adjacentCells = new ArrayList<>();
        System.out.println(cellPos[0]);
        for (int i = -1; i <= 1; i++) {
            if (cellPos[0] + i < 0 || cellPos[0] + i >= cells.length)
                continue;
            //System.out.println("SS");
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
        List<Cell> adjacentCells = getAdjacentCells(cell);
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
}
