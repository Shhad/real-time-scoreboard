package scoreboard;

import scoreboard.model.Game;
import scoreboard.model.Scoreboard;

import java.util.List;
import java.util.Scanner;

public class App {
    private static final Scanner scanner = new Scanner(System.in);
    private static final Scoreboard scoreboard = new Scoreboard();

    public static void main(String[] args) {
        System.out.println("-*- REAL TIME SCOREBOARD -*-");
        boolean running = true;

        while (running) {
            printMenu();
            System.out.print("Chose option: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> startNewGame();
                case "2" -> finishGame();
                case "3" -> updateScore();
                case "4" -> showGames();
                case "5" -> showGamesOrderedByScore();
                case "6" -> {
                    System.out.println("Volcano erupts... ^^^^^^^^");
                    running = false;
                }
                default -> System.out.println("Pstch... Volcano will erupt shortly....");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n------------------------------");
        System.out.println("1. Begin new match");
        System.out.println("2. Finish match");
        System.out.println("3. Update match score");
        System.out.println("4. Show all matches");
        System.out.println("5. Show all matches ordered by score");
        System.out.println("6. Volcano erupts!");
        System.out.println("------------------------------");
    }

    private static void startNewGame() {
        System.out.print("Enter home team name: ");
        String home = scanner.nextLine().trim();
        System.out.print("Enter away team name: ");
        String away = scanner.nextLine().trim();

        try {
            Game game = scoreboard.startGame(home, away);
            System.out.println("New match added: " + game);
        } catch (IllegalArgumentException e) {
            System.out.println("Exception" + e.getMessage());
        }
    }

    private static void finishGame() {
        if(checkIfGameExists()) return;

        showGames();
        System.out.print("Enter home team name OR match id: ");
        String home = scanner.nextLine().trim();
        try {
            int gameId = Integer.parseInt(home);
            // id sent
            scoreboard.finishGame(gameId);
        } catch (NumberFormatException e) {
            // team name sent
            System.out.print("Enter away team name: ");
            String away = scanner.nextLine().trim();

            scoreboard.finishGame(home, away);
        } catch (Exception e) {
            System.out.println("Error!!!!!!!! " + e.getMessage());
        }

        System.out.println("Match finished.");
    }

    private static void updateScore() {
        if(checkIfGameExists()) return;

        showGames();

        System.out.print("Enter home team name OR match id: ");
        String home = scanner.nextLine().trim();
        try {
            int gameId = Integer.parseInt(home);
            // id sent

            System.out.print("New home score : ");
            int homeScore = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("New away score : ");
            int awayScore = Integer.parseInt(scanner.nextLine().trim());
            scoreboard.updateScoreById(gameId, (short) homeScore, (short) awayScore);
        } catch (NumberFormatException e) {
            // team name sent
            System.out.print("Enter away team name: ");
            String away = scanner.nextLine().trim();

            System.out.print("New home score : ");
            int homeScore = Integer.parseInt(scanner.nextLine().trim());
            System.out.print("New away score : ");
            int awayScore = Integer.parseInt(scanner.nextLine().trim());
            scoreboard.updateScoreByTeams(home, away, (short) homeScore, (short) awayScore);
        } catch (Exception e) {
            System.out.println("Error!!!!!!!! " + e.getMessage());
        }

        System.out.println("New score set!");
    }

    private static boolean checkIfGameExists() {
        boolean ex = scoreboard.getAllGames().isEmpty();
        if(ex) System.out.println("No matches going on right now!");
        return ex;
    }

    private static void showGames() {
        checkIfGameExists();
        List<Game> summary = scoreboard.getSummary();

        System.out.println("\n=== Matches summary ===");
        int index = 1;
        for (Game g : summary) {
            System.out.println(index++ + ". " + g);
        }
    }

    private static void showGamesOrderedByScore() {
        checkIfGameExists();
        List<Game> summary = scoreboard.getSummaryOrdered();

        System.out.println("\n=== Matches summary ===");
        int index = 1;
        for (Game g : summary) {
            System.out.println(index++ + ". " + g);
        }
    }
}
