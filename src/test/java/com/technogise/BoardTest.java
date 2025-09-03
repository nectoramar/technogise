package com.technogise;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
public class BoardTest {

    @Test
    public void ladderIsApplied() {
        Board b = Board.withDefaults();
        MoveResult r = b.move(34, 3);
        assertEquals(85, r.getNewPos());
        assertTrue(r.isJumped());
    }

    @Test
    public void snakeIsApplied() {
        Board b = Board.withDefaults();
        MoveResult r = b.move(83, 4);
        assertEquals(32, r.getNewPos());
        assertTrue(r.isJumped());
    }

    @Test
    public void overshootStaysInPlace() {
        Board b = Board.withDefaults();
        MoveResult r = b.move(96, 5);
        assertEquals(96, r.getNewPos());
        assertFalse(r.isWon());
    }

    @Test
    public void exactHundredWins() {
        Board b = Board.withDefaults();
        MoveResult r = b.move(99, 1);
        assertEquals(100, r.getNewPos());
        assertTrue(r.isWon());
        assertEquals("Yay!! You won!!", r.getMessage());
    }

    @Test
    public void invalidDiceThrows() {
        Board b = Board.withDefaults();
        assertThrows(IllegalArgumentException.class, () -> b.move(0, 0));
        assertThrows(IllegalArgumentException.class, () -> b.move(0, 7));
    }
}
