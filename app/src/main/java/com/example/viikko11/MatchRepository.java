package com.example.viikko11;

import java.util.List;

// Match-specific repository
public class MatchRepository extends Repository<Match> {

    public MatchRepository() {
        // Empty match repo
        super();
    }

    public MatchRepository(List<Match> matches) {
        // Repo with match data
        super(matches);
    }

    public List<Match> filterByTeam(String teamName) {
        // Match contains team
        return filter(match ->
                match.getHomeTeam().equalsIgnoreCase(teamName)
                        || match.getAwayTeam().equalsIgnoreCase(teamName));
    }
}