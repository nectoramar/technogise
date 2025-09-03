package com.technogise;

import java.util.Scanner;

public final class GameRunner {
    public static void main(String[] args) {
        Board board = Board.withDefaults();
        int pos = Board.START;
        System.out.println("Start at 0. Enter dice (1-6). Ctrl+C to quit.");
        Scanner sc = new Scanner(System.in);
        try {
            while (true) {
                System.out.print("Dice: ");
                if (!sc.hasNextLine()) break;
                String line = sc.nextLine().trim();
                if (line.isEmpty()) continue;

                int dice;
                try {
                    dice = Dice.parse(line);
                } catch (Exception e) {
                    System.out.println("Invalid dice: " + e.getMessage());
                    continue;
                }

                MoveResult r = board.move(pos, dice);
                pos = r.getNewPos();
                if (r.isWon()) {
                    System.out.println("New position: " + pos + " — " + r.getMessage());
                    break;
                } else {
                    System.out.println("New position: " + pos + (r.isJumped() ? " (jump)" : ""));
                }
            }
        } finally {
            sc.close();
        }
    }
}
