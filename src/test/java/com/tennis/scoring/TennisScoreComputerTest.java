package com.tennis.scoring;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

class TennisScoreComputerTest {
    private final ByteArrayOutputStream outputStreamCaptor = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    void setUp() {
        System.setOut(new PrintStream(outputStreamCaptor));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    void testExampleSequence() {
        TennisScoreComputer.computeAndDisplayScores("ABABAA");
        String output = outputStreamCaptor.toString();
        assertTrue(output.contains("Player A wins the game"));
    }

    @Test
    void testInvalidCharacters() {
        assertThrows(IllegalArgumentException.class, 
            () -> TennisScoreComputer.computeAndDisplayScores("ABXAB"));
    }
}