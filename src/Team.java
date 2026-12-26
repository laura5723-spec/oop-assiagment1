import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

    public class Team {
        private String name;
        private final List<FootballPlayer> players;

        public Team(String name) {
            setName(name);
            this.players = new ArrayList<>();
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            if (name == null || name.isBlank()) {
                throw new IllegalArgumentException("Team name cannot be blank.");
            }
            this.name = name.trim();
        }

        public boolean addPlayer(FootballPlayer player) {
            if (player == null) {
                throw new IllegalArgumentException("Player cannot be null.");
            }
            if (findById(player.getId()).isPresent() || hasJerseyNumber(player.getJerseyNumber())) {
                return false;
            }
            return players.add(player);
        }

        public boolean removePlayerById(int id) {
            return players.removeIf(p -> p.getId() == id);
        }

        public Optional<FootballPlayer> findById(int id) {
            return players.stream().filter(p -> p.getId() == id).findFirst();
        }

        public List<FootballPlayer> findByName(String keyword) {
            if (keyword == null || keyword.isBlank()) {
                return List.of();
            }
            String lower = keyword.trim().toLowerCase();
            return players.stream()
                    .filter(p -> p.getName().toLowerCase().contains(lower))
                    .toList();
        }

        public boolean hasJerseyNumber(int jerseyNumber) {
            return players.stream().anyMatch(p -> p.getJerseyNumber() == jerseyNumber);
        }

        public List<FootballPlayer> getPlayers() {
            return Collections.unmodifiableList(players);
        }

        public int getPlayerCount() {
            return players.size();
        }

        public double getTotalMarketValue() {
            return players.stream().mapToDouble(FootballPlayer::getMarketValueMillion).sum();
        }

        public double getAverageMarketValue() {
            if (players.isEmpty()) {
                return 0.0;
            }
            return getTotalMarketValue() / players.size();
        }

        public int getTotalGoals() {
            return players.stream().mapToInt(FootballPlayer::getGoals).sum();
        }

        public long getAvailablePlayerCount() {
            return players.stream().filter(FootballPlayer::isAvailable).count();
        }

        public Optional<FootballPlayer> getTopScorer() {
            return players.stream().max(Comparator.comparingInt(FootballPlayer::getGoals));
        }

        @Override
        public String toString() {
            return String.format(
                    "Team{name='%s', count=%d, available=%d, totalValue=%.2fM, totalGoals=%d}",
                    name, players.size(), getAvailablePlayerCount(), getTotalMarketValue(), getTotalGoals()
            );
        }
    }


