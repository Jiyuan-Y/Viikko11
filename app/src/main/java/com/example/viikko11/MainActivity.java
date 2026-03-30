package com.example.viikko11;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;
import java.util.stream.Collectors;

// Main demo activity
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // Activity start
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // UI output view
        TextView tvResult = findViewById(R.id.tvResult);

        // Create repositories
        TeamRepository teamRepository =
                new TeamRepository(DataProvider.createTeamProvider().getData());

        PlayerRepository playerRepository =
                new PlayerRepository(DataProvider.createPlayerProvider().getData());

        MatchRepository matchRepository =
                new MatchRepository(DataProvider.createMatchProvider().getData());

        StringBuilder sb = new StringBuilder();

        // Filter teams
        sb.append("Teams in La Liga\n");
        sb.append("-------------------------\n");
        List<Team> laLigaTeams = teamRepository.filterByLeague("La Liga");
        for (Team team : laLigaTeams) {
            sb.append(team).append("\n");
        }

        // Filter players
        sb.append("\nPlayers in Bayern Munich\n");
        sb.append("-------------------------\n");
        List<Player> bayernPlayers = playerRepository.filterByTeam("Bayern Munich");
        for (Player player : bayernPlayers) {
            sb.append(player).append("\n");
        }

        // Custom iterator demo
        sb.append("\nTeam Iterator\n");
        sb.append("-------------------------\n");
        TeamIterator iterator = teamRepository.iterator();
        while (iterator.hasNext()) {
            sb.append(iterator.next().getName()).append("\n");
        }

        // Lambda sort demo
        sb.append("\nSorted Teams\n");
        sb.append("-------------------------\n");
        List<Team> sortedTeams = teamRepository.sort(
                (t1, t2) -> t1.getName().compareToIgnoreCase(t2.getName())
        );
        for (Team team : sortedTeams) {
            sb.append(team.getName()).append("\n");
        }

        // Stream map demo
        sb.append("\nMatch Names with Stream\n");
        sb.append("-------------------------\n");
        List<String> matchNames = matchRepository.getAll()
                .stream()
                .map(Match::getName)
                .collect(Collectors.toList());

        for (String name : matchNames) {
            sb.append(name).append("\n");
        }

        // Show result
        tvResult.setText(sb.toString());
    }
}