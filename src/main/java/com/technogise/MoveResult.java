package com.technogise;

public final class MoveResult {
    private final int oldPos;
    private final int dice;
    private final int newPos;
    private final boolean jumped;
    private final String message;
    private final boolean won;

    public MoveResult(int oldPos, int dice, int newPos, boolean jumped, String message, boolean won) {
        this.oldPos = oldPos;
        this.dice = dice;
        this.newPos = newPos;
        this.jumped = jumped;
        this.message = message;
        this.won = won;
    }

    public int getOldPos() {
        return oldPos;
    }

    public int getDice() {
        return dice;
    }

    public int getNewPos() {
        return newPos;
    }

    public boolean isJumped() {
        return jumped;
    }

    public String getMessage() {
        return message;
    }

    public boolean isWon() {
        return won;
    }
}
