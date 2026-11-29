package com.miicke.minesweeper;

import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;

import java.util.Objects;

public class Cell extends Button {
    private boolean bomb = false;
    private boolean flag = false;
    private boolean revealed = false;
    private final ImageView imageView = new ImageView();

    private final Image flagSprite = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/sprites/flag.png")));
    private final Image explosionSprite = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/sprites/explosion.png")));
    private final Image bombSprite = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/sprites/bomb.png")));


    public void reveal() {
        if (isRevealed() || isBomb() || isFlag())
            return;
        revealed = true;
        if(Launcher.game.hasClearedBoard()){
            Launcher.game.win();
        }
        if (Launcher.game.getAdjacentBombsCount(this) > 0 ) {
            int totalBombs = Launcher.game.getAdjacentBombsCount(this);
            setText(String.valueOf(totalBombs));
        }
        setDisable(true);

        setStyle(Settings.CELL_STYLE_REVEALED);
    }

    public boolean isRevealed() {
        return revealed;
    }

    public boolean isFlag() {
        return flag;
    }

    public Cell() {
        super();
        reset();
        setOnMouseClicked(this::onClick);
        setGraphic(imageView);
        setFont(Settings.gridFont);

        imageView.setPreserveRatio(true);
    }

    public void onClick(MouseEvent e) {
        if(isDisabled() || Launcher.game.isGameOver() || Launcher.game.isHasWon())
            return;

        if(e.getButton() == MouseButton.SECONDARY) {
            if(Launcher.game.flagsPlaced() >= Settings.BOMBS && !flag)
                return;
            if (!Launcher.game.isPlaying)
                return;

            if (flag)
                imageView.setImage(null);
            else
                imageView.setImage(flagSprite);

            flag = !flag;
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
            Launcher.game.gameOver(this);
            return;
        }
        reveal();
        Launcher.game.clearAdjacentCells(this);
    }

    public void reset() {
        imageView.setImage(null);
        setText("");
        setStyle(Settings.CELL_STYLE_START);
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

    public void setExplodeSprite() {
        imageView.setImage(explosionSprite);
    }

    public void setBombSprite() {
        imageView.setImage(bombSprite);
    }
}
