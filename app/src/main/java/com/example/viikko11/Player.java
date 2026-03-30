package com.example.viikko11;

// Player model class
public class Player implements SoccerEntity {
    private final String name;
    private final String position;
    private final String team;

    public Player(String name, String position, String team) {
        // Validate input
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Player name cannot be empty.");
        }
        if (position == null || position.trim().isEmpty()) {
            throw new IllegalArgumentException("Position cannot be empty.");
        }
        if (team == null || team.trim().isEmpty()) {
            throw new IllegalArgumentException("Team cannot be empty.");
        }

        this.name = name.trim();
        this.position = position.trim();
        this.team = team.trim();
    }

    @Override
    public String getId() {
        // Build player id
        return "PLAYER_" + name.replace(" ", "_").toUpperCase();
    }

    @Override
    public String getName() {
        // Return player name
        return name;
    }

    public String getPosition() {
        // Return position
        return position;
    }

    public String getTeam() {
        // Return team name
        return team;
    }

    @Override
    public String toString() {
        // Text for UI
        return name + " | " + position + " | " + team;
    }
}