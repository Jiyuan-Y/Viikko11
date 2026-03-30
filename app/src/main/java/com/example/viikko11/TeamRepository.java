package com.example.viikko11;

import java.util.List;

// Team-specific repository
public class TeamRepository extends Repository<Team> {

    public TeamRepository() {
        // Empty team repo
        super();
    }

    public TeamRepository(List<Team> teams) {
        // Repo with team data
        super(teams);
    }

    public List<Team> filterByLeague(String league) {
        // Filter by league
        return filter(team -> team.getLeague().equalsIgnoreCase(league));
    }

    public TeamIterator iterator() {
        // Custom team iterator
        return new TeamIterator(getAll());
    }
}