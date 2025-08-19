package com.tennis.scoring;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TennisGameTest {
    private TennisGame game;

    @BeforeEach
    void setUp() {
        game = new TennisGame();
    }

    @Test
    void testBasicScoring() {
        game.scorePoint('A');
        assertEquals("Player A : 15 / Player B : 0", game.getCurrentScore());
        
        game.scorePoint('B');
        assertEquals("Player A : 15 / Player B : 15", game.getCurrentScore());
    }

    @Test
    void testPlayerAWinsGame() {
        game.scorePoint('A');
        game.scorePoint('A');
        game.scorePoint('A');
        game.scorePoint('A');
        
        assertTrue(game.isGameOver());
        assertEquals("Player A wins the game", game.getCurrentScore());
    }

    @Test
    void testDeuce() {
        reachDeuce();
        assertEquals("Deuce", game.getCurrentScore());
    }

    @Test
    void testAdvantageAndWin() {
        reachDeuce();
        game.scorePoint('A');
        game.scorePoint('A');
        
        assertTrue(game.isGameOver());
    }

    private void reachDeuce() {
        game.scorePoint('A');
        game.scorePoint('A');
        game.scorePoint('A');
        game.scorePoint('B');
        game.scorePoint('B');
        game.scorePoint('B');
    }
}