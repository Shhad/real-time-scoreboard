package scoreboard.model;

import java.time.Instant;
import java.util.Objects;

public class Game {
    private final String homeTeam;
    private final String awayTeam;
    private Score score;

    public Game(String homeTeam, String awayTeam) {
        if (homeTeam == null || awayTeam == null || homeTeam.isBlank() || awayTeam.isBlank()) {
            throw new IllegalArgumentException("Teams cannot be null or blank");
        }
        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
        this.score = new Score();
    }

    public String getHomeTeam() {
        return homeTeam;
    }

    public String getAwayTeam() {
        return awayTeam;
    }

    public Score getScore() {
        return score;
    }

    public int getTotalScore() {
        return this.score.getHomeScore() + this.score.getAwayScore();
    }

    public boolean updateScore(short homeScore, short awayScore) {
        try {
            this.score = new Score(homeScore, awayScore);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    @Override
    public String toString() {
        return this.homeTeam + " - "  + this.awayTeam + ": " + this.score.getHomeScore() + " - " + this.score.getAwayScore();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Game)) return false;
        Game game = (Game) o;
        return Objects.equals(this.homeTeam, game.homeTeam) &&
                Objects.equals(this.awayTeam, game.awayTeam) && Objects.equals(this.score, game.score);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.homeTeam, this.awayTeam, this.score.getHomeScore(), this.score.getAwayScore());
    }
}
