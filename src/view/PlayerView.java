package view;

import model.Player;
import java.util.List;

public class PlayerView {
    public void displayPlayer(Player p) {
        System.out.println("ID: " + p.getId() + ", Name: " + p.getName() +
                ", Team: " + p.getTeam() + ", Role: " + p.getRole() +
                ", Runs: " + p.getRuns() + ", Wickets: " + p.getWickets());
    }

    public void displayAllPlayers(List<Player> players) {
        for (Player p : players) {
            displayPlayer(p);
        }
    }
}
