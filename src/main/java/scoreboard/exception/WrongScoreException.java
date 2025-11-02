package scoreboard.exception;

public class WrongScoreException extends IllegalArgumentException {
    public WrongScoreException(String message) {
        super(message);
    }
}
