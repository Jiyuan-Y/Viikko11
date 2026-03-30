package com.example.viikko11;

import java.util.List;
import java.util.NoSuchElementException;

// Iterator for teams
public class TeamIterator implements CustomIterator<Team> {
    private final List<Team> teams;
    private int index;

    public TeamIterator(List<Team> teams) {
        // Store team list
        if (teams == null) {
            throw new IllegalArgumentException("Team list cannot be null.");
        }
        this.teams = teams;
        this.index = 0;
    }

    @Override
    public boolean hasNext() {
        // More teams left?
        return index < teams.size();
    }

    @Override
    public Team next() {
        // Return current team
        if (!hasNext()) {
            throw new NoSuchElementException("No more teams.");
        }
        return teams.get(index++);
    }
}