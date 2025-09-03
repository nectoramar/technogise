package com.technogise;

import java.util.*;

public final class Board {
    public static final int START = 0;
    public static final int END = 100;

    private final Map<Integer, Integer> jumps; // from -> to

    private Board(Map<Integer, Integer> jumps) {
        this.jumps = Collections.unmodifiableMap(new HashMap<Integer, Integer>(jumps));
    }

    public static Board withDefaults() {
        // 4 ladders, 4 snakes
        List<Jump> defs = Arrays.<Jump>asList(
                new Ladder(7, 33),
                new Ladder(21, 42),
                new Ladder(37, 85),
                new Ladder(51, 72),
                new Ladder(5, 20),

                new Snake(36, 19),
                new Snake(65, 35),
                new Snake(87, 32),
                new Snake(97, 78)
        );
        Map<Integer, Integer> map = new HashMap<Integer, Integer>();
        for (Jump j : defs) {
            if (j.from() < 1 || j.from() > 99 || j.to() < 1 || j.to() > 99) {
                throw new IllegalArgumentException("Jumps must be on 1..99");
            }
            if (map.put(j.from(), j.to()) != null) {
                throw new IllegalArgumentException("Overlapping jump at " + j.from());
            }
        }
        return new Board(map);
    }

    public MoveResult move(int currentPos, int dice) {
        if (currentPos < START || currentPos > END)
            throw new IllegalArgumentException("Invalid current position: " + currentPos);
        if (dice < 1 || dice > 6)
            throw new IllegalArgumentException("Dice must be 1..6");

        if (currentPos == END) {
            return new MoveResult(currentPos, dice, END, false, "Already won", true);
        }

        int tentative = currentPos + dice;
        if (tentative > END) {
            return new MoveResult(currentPos, dice, currentPos, false, "Overshoot; stay", false);
        }

        boolean jumped = false;
        int after = tentative;
        Integer jumpTo = jumps.get(tentative);
        if (jumpTo != null) {
            after = jumpTo;
            jumped = true;
        }

        boolean won = (after == END);
        String msg = won ? "Yay!! You won!!" : (jumped ? "Jump applied" : "Moved");
        return new MoveResult(currentPos, dice, after, jumped, msg, won);
    }
}
