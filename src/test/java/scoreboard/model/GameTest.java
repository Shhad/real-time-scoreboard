package scoreboard.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameTest {

    private Game game;

    @BeforeEach
    void setUp() {
        game = new Game("Poland", "Germany");
    }

    @Test
    void constructorShouldInitializeTeamsAndScore() {
        assertEquals("Poland", game.getHomeTeam());
        assertEquals("Germany", game.getAwayTeam());
        assertNotNull(game.getScore());
        assertEquals(0, game.getScore().getHomeScore());
        assertEquals(0, game.getScore().getAwayScore());
    }

    @Test
    void constructorShouldThrowWhenTeamsAreBlankOrNull() {
        assertThrows(IllegalArgumentException.class, () -> new Game("", "Germany"));
        assertThrows(IllegalArgumentException.class, () -> new Game("Poland", ""));
        assertThrows(IllegalArgumentException.class, () -> new Game(null, "Germany"));
        assertThrows(IllegalArgumentException.class, () -> new Game("Poland", null));
    }

    @Test
    void updateScoreShouldChangeValuesCorrectly() {
        boolean updated = game.updateScore((short) 3, (short) 2);
        assertTrue(updated);
        assertEquals(3, game.getScore().getHomeScore());
        assertEquals(2, game.getScore().getAwayScore());
        assertEquals(5, game.getTotalScore());
    }

    @Test
    void updateScoreShouldReturnFalseIfInvalidScores() {
        boolean updated = game.updateScore((short) -1, (short) 1);
        assertFalse(updated);
    }

    @Test
    void totalScoreShouldBeSumOfHomeAndAway() {
        game.updateScore((short) 2, (short) 5);
        assertEquals(7, game.getTotalScore());
    }

    @Test
    void toStringShouldReturnFormattedGameInfo() {
        game.updateScore((short) 1, (short) 0);
        String result = game.toString();
        assertTrue(result.contains("Poland - Germany: 1 - 0"));
    }

    @Test
    void equalsAndHashCodeShouldWorkForSameTeamsAndScore() {
        Game g1 = new Game("Spain", "Italy");
        Game g2 = new Game("Spain", "Italy");
        g2.updateScore((short) 0, (short) 0);

        assertEquals(g1, g2);
        assertEquals(g1.hashCode(), g2.hashCode());
    }

    @Test
    void equalsShouldReturnFalseForDifferentTeamsOrScore() {
        Game g1 = new Game("Spain", "Italy");
        Game g2 = new Game("France", "Italy");
        Game g3 = new Game("Spain", "Italy");
        g3.updateScore((short) 1, (short) 0);

        assertNotEquals(g1, g2);
        assertNotEquals(g1, g3);
    }
}
