package com.example.viikko11;

// Team model class
public class Team implements SoccerEntity {
    private final String name;
    private final String country;
    private final String league;

    public Team(String name, String country, String league) {
        // Validate input
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Team name cannot be empty.");
        }
        if (country == null || country.trim().isEmpty()) {
            throw new IllegalArgumentException("Country cannot be empty.");
        }
        if (league == null || league.trim().isEmpty()) {
            throw new IllegalArgumentException("League cannot be empty.");
        }

        this.name = name.trim();
        this.country = country.trim();
        this.league = league.trim();
    }

    @Override
    public String getId() {
        // Build team id
        return "TEAM_" + name.replace(" ", "_").toUpperCase();
    }

    @Override
    public String getName() {
        // Return team name
        return name;
    }

    public String getCountry() {
        // Return country
        return country;
    }

    public String getLeague() {
        // Return league
        return league;
    }

    @Override
    public String toString() {
        // Text for UI
        return name + " | " + country + " | " + league;
    }
}