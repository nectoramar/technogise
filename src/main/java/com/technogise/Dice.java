package com.technogise;

public final class Dice {
    private Dice() {}
    public static int parse(String input) {
        int d = Integer.parseInt(input.trim());
        if (d < 1 || d > 6) throw new IllegalArgumentException("Dice must be 1..6");
        return d;
    }
}
