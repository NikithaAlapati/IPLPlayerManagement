package controller;

import model.Player;
import java.util.*;

public class PlayerController {
    private List<Player> players = new ArrayList<>();

    public void addPlayer(Player p) {
        players.add(p);
    }

    public List<Player> getAllPlayers() {
        return players;
    }

    public Player getTopScorer() {
        return Collections.max(players, Comparator.comparing(Player::getRuns));
    }

    public Player getTopWicketTaker() {
        return Collections.max(players, Comparator.comparing(Player::getWickets));
    }
}
