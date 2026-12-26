 import java.util.Objects;

    public class FootballPlayer {
        private static int nextId = 1;

        private final int id;
        private String name;
        private String position;
        private int jerseyNumber;
        private double marketValueMillion;
        private boolean available;
        private int goals;
        private int assists;

        public FootballPlayer(String name, String position, int jerseyNumber, double marketValueMillion, boolean available) {
            this.id = generateNextId();
            setName(name);
            setPosition(position);
            setJerseyNumber(jerseyNumber);
            setMarketValueMillion(marketValueMillion);
            this.available = available;
            this.goals = 0;
            this.assists = 0;
        }

        private static synchronized int generateNextId() {
            return nextId++;
        }

        public int getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            if (name == null || name.isBlank()) {
                throw new IllegalArgumentException("Player name cannot be blank.");
            }
            this.name = name.trim();
        }

        public String getPosition() {
            return position;
        }

        public void setPosition(String position) {
            if (position == null || position.isBlank()) {
                throw new IllegalArgumentException("Position cannot be blank.");
            }
            this.position = position.trim();
        }

        public int getJerseyNumber() {
            return jerseyNumber;
        }

        public void setJerseyNumber(int jerseyNumber) {
            if (jerseyNumber < 1 || jerseyNumber > 99) {
                throw new IllegalArgumentException("Jersey number must be between 1 and 99.");
            }
            this.jerseyNumber = jerseyNumber;
        }

        public double getMarketValueMillion() {
            return marketValueMillion;
        }

        public void setMarketValueMillion(double marketValueMillion) {
            if (marketValueMillion < 0 || Double.isNaN(marketValueMillion) || Double.isInfinite(marketValueMillion)) {
                throw new IllegalArgumentException("Market value must be a non-negative finite number.");
            }
            this.marketValueMillion = marketValueMillion;
        }

        public boolean isAvailable() {
            return available;
        }

        public void setAvailable(boolean available) {
            this.available = available;
        }

        public int getGoals() {
            return goals;
        }

        public int getAssists() {
            return assists;
        }

        // Behavior 1: train and adjust market value
        public void train(double valueIncreaseMillion) {
            if (valueIncreaseMillion < 0) {
                throw new IllegalArgumentException("Training value increase cannot be negative.");
            }
            if (!available) {
                throw new IllegalStateException("Injured or unavailable player cannot complete full training.");
            }
            this.marketValueMillion += valueIncreaseMillion;
        }

        // Behavior 2: record match statistics
        public void recordMatchStats(int scoredGoals, int madeAssists) {
            if (scoredGoals < 0 || madeAssists < 0) {
                throw new IllegalArgumentException("Goals and assists cannot be negative.");
            }
            this.goals += scoredGoals;
            this.assists += madeAssists;
        }

        // Behavior 3: toggle availability status
        public void toggleAvailability() {
            this.available = !this.available;
        }

        @Override
        public String toString() {
            return String.format(
                    "FootballPlayer{id=%d, name='%s', position='%s', #%d, value=%.2fM, available=%s, G=%d, A=%d}",
                    id, name, position, jerseyNumber, marketValueMillion, available, goals, assists
            );
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (!(o instanceof FootballPlayer that)) return false;
            return id == that.id;
        }

        @Override
        public int hashCode() {
            return Objects.hash(id);
        }
    }