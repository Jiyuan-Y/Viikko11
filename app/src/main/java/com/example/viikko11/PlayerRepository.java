package com.example.viikko11;

import java.util.List;

// Player-specific repository
public class PlayerRepository extends Repository<Player> {

    public PlayerRepository() {
        // Empty player repo
        super();
    }

    public PlayerRepository(List<Player> players) {
        // Repo with player data
        super(players);
    }

    public List<Player> filterByTeam(String teamName) {
        // Filter players by team
        return filter(player -> player.getTeam().equalsIgnoreCase(teamName));
    }
}