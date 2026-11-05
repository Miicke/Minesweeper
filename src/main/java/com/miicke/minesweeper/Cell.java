package com.miicke.minesweeper;

import javafx.scene.control.Button;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

public class Cell extends Button {
    private boolean isBomb = false;

    public Cell() {
        super();
        setFont(Font.font("Arial", FontWeight.BOLD, 12));

        setOnAction(e -> onClick());
    }

    public void onClick() {
        if(isDisabled())
            return;
        if(!Launcher.game.isPlaying)
        {
            Launcher.game.isPlaying = true;
            Launcher.game.placeBombs(20, this);
        }
        if (isBomb) {
            System.out.println("GameOver");
        }

    }

    public void reset() {
        setText("");
        setDisabled(false);
        isBomb = false;
    }

    public boolean isBomb() {
        return isBomb;
    }

    public void placeBomb() {
        isBomb = true;
    }

}
