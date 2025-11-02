package scoreboard.model;

import java.util.*;
import java.util.stream.Collectors;

// TODO: Update requirements, if there is possibility to have same teams playing in two games at the same time.
// TODO: For example U21, or substitutes' bench play.
// TODO: After update of requirements, remove unnecessary code
public class Scoreboard {
    private final Map<String, Game> games = new LinkedHashMap<>();

    private String key(String home, String away) {
        return home.toLowerCase() + "-" + away.toLowerCase();
    }

    public Game startGame(String homeTeam, String awayTeam) {
        String id = key(homeTeam, awayTeam);
        if (games.containsKey(id)) {
            throw new IllegalArgumentException("Game already started");
        }
        Game game = new Game(homeTeam, awayTeam);
        this.games.put(id, game);
        return game;
    }

    public void finishGame(String homeTeam, String awayTeam) {
        this.games.remove(key(homeTeam, awayTeam));
    }

    public void finishGame(int gameId) {
        List<String> keysList = new ArrayList<>(this.games.keySet());
        this.games.remove(keysList.get(gameId - 1));
    }

    public void updateScoreByTeams(String homeTeam, String awayTeam, short homeScore, short awayScore) {
        updateScore(this.games.get(key(homeTeam, awayTeam)), homeScore, awayScore);
    }

    public void updateScoreById(int gameId, short homeScore, short awayScore) {
        List<String> keysList = new ArrayList<>(this.games.keySet());
        updateScore(this.games.get(keysList.get(gameId - 1)), homeScore, awayScore);
    }

    private void updateScore(Game game, short homeScore, short awayScore) {
        if (game == null) throw new NoSuchElementException("Game not found");
        game.updateScore(homeScore, awayScore);
    }

    public List<Game> getSummary() {
        return new ArrayList<>(games.values());
    }

    public List<Game> getSummaryOrdered() {
        List<Game> gameList = new ArrayList<>(games.values());

        return gameList.stream()
                .sorted(Comparator
                        .comparingInt(Game::getTotalScore).reversed()
                        .thenComparing(gameList::indexOf, Comparator.reverseOrder()))
                .collect(Collectors.toList());
    }

    public Collection<Game> getAllGames() {
        return Collections.unmodifiableCollection(games.values());
    }
}
