package scoreboard.model;

import scoreboard.exception.WrongScoreException;

public class Score {
    private final short homeScore;
    private final short awayScore;

    public Score() {
        this.homeScore = 0;
        this.awayScore = 0;
    }

    public Score(short homeScore, short awayScore) {
        if(homeScore < 0 || awayScore < 0) {
            throw new WrongScoreException("Score cannot be negative!");
        }
        this.homeScore = homeScore;
        this.awayScore = awayScore;
    }

    public short getHomeScore() {
        return this.homeScore;
    }

    public short getAwayScore() {
        return this.awayScore;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Score score)) return false;
        return homeScore == score.homeScore &&
                awayScore == score.awayScore;
    }
}
