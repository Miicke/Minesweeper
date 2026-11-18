package com.miicke.minesweeper;

import javafx.scene.control.Button;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class Cell extends Button {
    private boolean bomb = false;
    private boolean flag = false;
    private boolean revealed = false;

    public void reveal() {
        if (isRevealed() || isBomb() || isFlag())
            return;
        revealed = true;
        if(Launcher.game.hasClearedBoard()){
            Launcher.game.win();
        }
        if (Launcher.game.getAdjacentBombs(this) > 0 ) {
            int totalBombs = Launcher.game.getAdjacentBombs(this);
            setText(String.valueOf(totalBombs));
        }
        setDisable(true);

        setStyle("-fx-background-color: #BBBBBB; -fx-opacity: 1.0; -fx-background-radius: 0;");
    }

    public boolean isRevealed() {
        return revealed;
    }

    public boolean isFlag() {
        return flag;
    }

    public Cell() {
        super();
        setFont(Font.font("Arial", FontWeight.BOLD, 12));
        reset();
        setOnMouseClicked(this::onClick);
    }

    public void onClick(MouseEvent e) {
        if(isDisabled())
            return;

        if(e.getButton() == MouseButton.SECONDARY) {
            if (!Launcher.game.isPlaying)
                return;
            if (flag) {
                flag = false;
                setText("");
            } else {
                flag = true;
                setText("\uD83D\uDEA9");
            }
            Launcher.gameView.updateFlagsLeft();
            return;
        }
        if (flag)
            return;

        if(!Launcher.game.isPlaying)
        {
            Launcher.game.isPlaying = true;
            Launcher.game.placeBombs(this);
        }

        if (bomb) {
            System.out.println("GameOver");
            Launcher.game.gameOver(this);
            return;
        }
        reveal();
        Launcher.game.clearAdjacentCells(this);
    }

    public void reset() {
        setText("");
        setStyle("-fx-border-color: black;" +
                " -fx-border-width: 1px;" +
                " -fx-border-style: solid;" +
                " -fx-border-radius: 0;" +
                " -fx-background-radius: 0;");
        setDisable(false);
        bomb = false;
        flag = false;
        revealed = false;
    }

    public boolean isBomb() {
        return bomb;
    }

    public void placeBomb() {
        bomb = true;
    }

}
