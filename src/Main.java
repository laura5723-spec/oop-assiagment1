import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        Team team = new Team("Astana United");

        FootballPlayer p1 = new FootballPlayer("Ali", "Forward", 9, 12.5, true);
        FootballPlayer p2 = new FootballPlayer("Daniyar", "Midfielder", 8, 8.0, true);
        FootballPlayer p3 = new FootballPlayer("Timur", "Defender", 4, 5.5, false);

        team.addPlayer(p1);
        team.addPlayer(p2);
        team.addPlayer(p3);

        p1.recordMatchStats(2, 1);
        p2.recordMatchStats(1, 3);
        p1.train(1.5);

        p3.toggleAvailability();
        p3.train(0.5);

        System.out.println(team);
        System.out.println("Average market value: " + team.getAverageMarketValue());

        Optional<FootballPlayer> topScorer = team.getTopScorer();
        topScorer.ifPresent(player -> System.out.println("Top scorer: " + player));

        for (FootballPlayer player : team.getPlayers()) {
            System.out.println(player);
        }
    }
}