package main;
import model.Player;
import view.PlayerView;
import controller.PlayerController;

public class Main {
    public static void main(String[] args) {
        PlayerController controller = new PlayerController();
        PlayerView view = new PlayerView();

        controller.addPlayer(new Player(1, "Maxwell", "RCB", "Batsman", 400, 5));
        controller.addPlayer(new Player(2, "Jasprit Bumrah", "MI", "Bowler", 500, 145));
        controller.addPlayer(new Player(3, "MS Dhoni", "CSK", "Batsman", 5000, 2));

        System.out.println("All Players:");
        view.displayAllPlayers(controller.getAllPlayers());

        System.out.println("\nTop Scorer:");
        view.displayPlayer(controller.getTopScorer());

        System.out.println("\nTop Wicket-Taker:");
        view.displayPlayer(controller.getTopWicketTaker());
    }
}
