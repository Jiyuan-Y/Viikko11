package com.example.viikko11;

import java.util.ArrayList;
import java.util.List;

// Generic sample data provider
public class DataProvider<T extends SoccerEntity> {
    private final List<T> data;

    public DataProvider(List<T> data) {
        // Store sample data
        if (data == null) {
            throw new IllegalArgumentException("Data cannot be null.");
        }
        this.data = new ArrayList<>(data);
    }

    public List<T> getData() {
        // Return data copy
        return new ArrayList<>(data);
    }

    public static DataProvider<Team> createTeamProvider() {
        // Sample teams
        List<Team> teams = new ArrayList<>();
        teams.add(new Team("FC Barcelona", "Spain", "La Liga"));
        teams.add(new Team("Manchester United", "England", "Premier League"));
        teams.add(new Team("Bayern Munich", "Germany", "Bundesliga"));
        teams.add(new Team("Juventus", "Italy", "Serie A"));
        teams.add(new Team("Paris Saint-Germain", "France", "Ligue 1"));
        return new DataProvider<>(teams);
    }

    public static DataProvider<Player> createPlayerProvider() {
        // Sample players
        List<Player> players = new ArrayList<>();
        players.add(new Player("Lionel Messi", "Forward", "FC Barcelona"));
        players.add(new Player("Cristiano Ronaldo", "Forward", "Juventus"));
        players.add(new Player("Robert Lewandowski", "Forward", "Bayern Munich"));
        players.add(new Player("Bruno Fernandes", "Midfielder", "Manchester United"));
        players.add(new Player("Joshua Kimmich", "Midfielder", "Bayern Munich"));
        return new DataProvider<>(players);
    }

    public static DataProvider<Match> createMatchProvider() {
        // Sample matches
        List<Match> matches = new ArrayList<>();
        matches.add(new Match("FC Barcelona", "Real Madrid", "2-1"));
        matches.add(new Match("Manchester United", "Liverpool", "0-3"));
        matches.add(new Match("Bayern Munich", "Borussia Dortmund", "4-2"));
        matches.add(new Match("Juventus", "AC Milan", "1-1"));
        matches.add(new Match("Paris Saint-Germain", "Lyon", "3-0"));
        return new DataProvider<>(matches);
    }
}