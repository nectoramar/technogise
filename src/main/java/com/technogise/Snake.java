package com.technogise;

public final class Snake implements Jump {
    private final int from;
    private final int to;

    public Snake(int from, int to) {
        if (from <= to) throw new IllegalArgumentException("Snake must go down (from > to)");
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
