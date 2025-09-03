package com.technogise;

public final class Ladder implements Jump {
    private final int from;
    private final int to;

    public Ladder(int from, int to) {
        if (from >= to) throw new IllegalArgumentException("Ladder must go up (from < to)");
        this.from = from;
        this.to = to;
    }

    public int from() {
        return from;
    }

    public int to() {
        return to;
    }
}
