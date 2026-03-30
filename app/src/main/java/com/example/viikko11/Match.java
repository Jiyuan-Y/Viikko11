package com.example.viikko11;

// Match model class
public class Match implements SoccerEntity {
    private final String homeTeam;
    private final String awayTeam;
    private final String score;

    public Match(String homeTeam, String awayTeam, String score) {
        // Validate input
        if (homeTeam == null || homeTeam.trim().isEmpty()) {
            throw new IllegalArgumentException("Home team cannot be empty.");
        }
        if (awayTeam == null || awayTeam.trim().isEmpty()) {
            throw new IllegalArgumentException("Away team cannot be empty.");
        }
        if (score == null || score.trim().isEmpty()) {
            throw new IllegalArgumentException("Score cannot be empty.");
        }

        this.homeTeam = homeTeam.trim();
        this.awayTeam = awayTeam.trim();
        this.score = score.trim();
    }

    @Override
    public String getId() {
        // Build match id
        return "MATCH_" + homeTeam.replace(" ", "_").toUpperCase()
                + "_VS_"
                + awayTeam.replace(" ", "_").toUpperCase();
    }

    @Override
    public String getName() {
        // Match title
        return homeTeam + " vs " + awayTeam;
    }

    public String getHomeTeam() {
        // Return home team
        return homeTeam;
    }

    public String getAwayTeam() {
        // Return away team
        return awayTeam;
    }

    public String getScore() {
        // Return score
        return score;
    }

    @Override
    public String toString() {
        // Text for UI
        return homeTeam + " vs " + awayTeam + " | " + score;
    }
}