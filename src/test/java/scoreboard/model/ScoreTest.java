package scoreboard.model;

import org.junit.jupiter.api.Test;
import scoreboard.exception.WrongScoreException;

import static org.junit.jupiter.api.Assertions.*;

class ScoreTest {

    @Test
    void defaultConstructorShouldInitializeScoresToZero() {
        Score score = new Score();
        assertEquals(0, score.getHomeScore());
        assertEquals(0, score.getAwayScore());
    }

    @Test
    void parameterizedConstructorShouldSetScoresCorrectly() {
        Score score = new Score((short) 3, (short) 2);
        assertEquals(3, score.getHomeScore());
        assertEquals(2, score.getAwayScore());
    }

    @Test
    void constructorShouldThrowWhenNegativeHomeScore() {
        assertThrows(WrongScoreException.class, () -> new Score((short) -1, (short) 2));
    }

    @Test
    void constructorShouldThrowWhenNegativeAwayScore() {
        assertThrows(WrongScoreException.class, () -> new Score((short) 2, (short) -1));
    }

    @Test
    void equalsShouldReturnTrueForSameScores() {
        Score s1 = new Score((short) 1, (short) 1);
        Score s2 = new Score((short) 1, (short) 1);
        assertEquals(s1, s2);
    }

    @Test
    void equalsShouldReturnFalseForDifferentScores() {
        Score s1 = new Score((short) 1, (short) 0);
        Score s2 = new Score((short) 0, (short) 1);
        assertNotEquals(s1, s2);
    }
}
