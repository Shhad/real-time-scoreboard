package scoreboard.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Scoreboard unit tests")
class ScoreboardTest {

    private Scoreboard scoreboard;

    @BeforeEach
    void setup() {
        scoreboard = new Scoreboard();
    }

    @Test
    @DisplayName("Should start a new game successfully")
    void testStartGame() {
        Game g = scoreboard.startGame("Mexico", "Canada");
        assertNotNull(g);
        assertEquals("Mexico", g.getHomeTeam());
        assertEquals("Canada", g.getAwayTeam());
        assertEquals(0, g.getScore().getHomeScore());
        assertEquals(0, g.getScore().getAwayScore());
        assertEquals(1, scoreboard.getAllGames().size());
    }

    @Test
    @DisplayName("Should throw when starting the same game twice")
    void testStartSameGameTwice() {
        scoreboard.startGame("Mexico", "Canada");
        assertThrows(IllegalArgumentException.class, () ->
                scoreboard.startGame("Mexico", "Canada"));
    }

    @Test
    @DisplayName("Should finish game by team names")
    void testFinishGameByTeams() {
        scoreboard.startGame("Spain", "Brazil");
        assertEquals(1, scoreboard.getAllGames().size());
        scoreboard.finishGame("Spain", "Brazil");
        assertEquals(0, scoreboard.getAllGames().size());
    }

    @Test
    @DisplayName("Should finish game by ID")
    void testFinishGameById() {
        scoreboard.startGame("Mexico", "Canada");
        scoreboard.startGame("Spain", "Brazil");
        assertEquals(2, scoreboard.getAllGames().size());

        scoreboard.finishGame(1);
        assertEquals(1, scoreboard.getAllGames().size());
        assertEquals("Spain", scoreboard.getSummary().get(0).getHomeTeam());
    }

    @Test
    @DisplayName("Should update score by teams")
    void testUpdateScoreByTeams() {
        scoreboard.startGame("Mexico", "Canada");
        scoreboard.updateScoreByTeams("Mexico", "Canada", (short) 3, (short) 1);
        Game g = scoreboard.getSummary().get(0);
        assertEquals(3, g.getScore().getHomeScore());
        assertEquals(1, g.getScore().getAwayScore());
        assertEquals(4, g.getTotalScore());
    }

    @Test
    @DisplayName("Should update score by ID")
    void testUpdateScoreById() {
        scoreboard.startGame("Spain", "Brazil");
        scoreboard.updateScoreById(1, (short) 2, (short) 2);
        Game g = scoreboard.getSummary().get(0);
        assertEquals(2, g.getScore().getHomeScore());
        assertEquals(2, g.getScore().getAwayScore());
    }

    @Test
    @DisplayName("Should throw when updating non-existing game")
    void testUpdateNonExistingGame() {
        assertThrows(NoSuchElementException.class, () ->
                scoreboard.updateScoreByTeams("Unknown", "Teams", (short) 1, (short) 1));
    }

    @Test
    @DisplayName("Should return unmodifiable list from getAllGames")
    void testGetAllGamesUnmodifiable() {
        scoreboard.startGame("Germany", "France");
        var allGames = scoreboard.getAllGames();
        assertThrows(UnsupportedOperationException.class, () -> allGames.clear());
    }

    @Test
    @DisplayName("Should order summary by total score and addition order")
    void testSummaryOrdered() {
        scoreboard.startGame("Mexico", "Canada");
        scoreboard.startGame("Spain", "Brazil");
        scoreboard.startGame("Germany", "France");

        scoreboard.updateScoreByTeams("Mexico", "Canada", (short) 0, (short) 5); // total 5
        scoreboard.updateScoreByTeams("Spain", "Brazil", (short) 2, (short) 2);  // total 4
        scoreboard.updateScoreByTeams("Germany", "France", (short) 3, (short) 3); // total 6

        List<Game> ordered = scoreboard.getSummaryOrdered();

        assertEquals("Germany", ordered.get(0).getHomeTeam()); // highest total first
        assertEquals("Mexico", ordered.get(1).getHomeTeam());
        assertEquals("Spain", ordered.get(2).getHomeTeam());
    }

    @Test
    @DisplayName("Should maintain insertion order when scores are equal")
    void testSameTotalScoreOrder() {
        scoreboard.startGame("Poland", "Italy");
        scoreboard.startGame("USA", "Japan");

        scoreboard.updateScoreByTeams("Poland", "Italy", (short) 1, (short) 1); // total 2
        scoreboard.updateScoreByTeams("USA", "Japan", (short) 1, (short) 1);   // total 2

        List<Game> ordered = scoreboard.getSummaryOrdered();

        assertEquals("USA", ordered.get(0).getHomeTeam());
        assertEquals("Poland", ordered.get(1).getHomeTeam());
    }
}
