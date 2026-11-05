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
        if (isRevealed() || isBomb())
            return;
        revealed = true;

        if (Launcher.game.getAdjacentBombs(this) > 0 ) {
            int totalBombs = Launcher.game.getAdjacentBombs(this);
            System.out.println("fount a total of " + totalBombs);
            setText(String.valueOf(totalBombs));
        }

        setDisable(true);
    }

    public boolean isRevealed() {
        return revealed;
    }

    public Cell() {
        super();
        setFont(Font.font("Arial", FontWeight.BOLD, 12));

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
                setText("F");
            }
            return;
        }
        if (flag)
            return;

        if(!Launcher.game.isPlaying)
        {
            Launcher.game.isPlaying = true;
            Launcher.game.placeBombs(20, this);
        }

        if (bomb) {
            System.out.println("GameOver");
            return;
        }
        reveal();

        Launcher.game.clearAdjacentCells(this);
        System.out.println(Launcher.game.findCellPos(this)[0] + ":" + Launcher.game.findCellPos(this)[1]);
    }

    public void reset() {
        setText("");
        setDisabled(false);
        bomb = false;
    }

    public boolean isBomb() {
        return bomb;
    }

    public void placeBomb() {
        bomb = true;
    }

}
