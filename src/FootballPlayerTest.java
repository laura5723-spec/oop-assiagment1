public class FootballPlayerTest {
    public static void main(String[] args) {
        testNormalFlow();
        testBoundaryValues();
        testInvalidInputs();
        System.out.println("All FootballPlayerTest checks passed.");
    }

    private static void testNormalFlow() {
        Team team = new Team("Test FC");
        FootballPlayer p1 = new FootballPlayer("Player One", "Forward", 10, 10.0, true);
        FootballPlayer p2 = new FootballPlayer("Player Two", "Midfielder", 7, 20.0, true);

        assertTrue(team.addPlayer(p1), "Should add p1");
        assertTrue(team.addPlayer(p2), "Should add p2");
        assertEquals(2, team.getPlayerCount(), "Team should have 2 players");

        p1.recordMatchStats(3, 2);
        p1.train(2.5);
        assertEquals(3, p1.getGoals(), "Goals should be 3");
        assertEquals(2, p1.getAssists(), "Assists should be 2");
        assertEquals(12.5, p1.getMarketValueMillion(), "Market value should be 12.5");

        assertTrue(team.findById(p1.getId()).isPresent(), "Should find p1 by id");
        assertEquals(1, team.findByName("Two").size(), "Should find p2 by name");
        assertEquals(p1, team.getTopScorer().orElseThrow(), "p1 should be top scorer");

        assertTrue(team.removePlayerById(p2.getId()), "Should remove p2");
        assertEquals(1, team.getPlayerCount(), "Team should have 1 player left");
    }

    private static void testBoundaryValues() {
        FootballPlayer minJersey = new FootballPlayer("Min", "GK", 1, 0.0, true);
        FootballPlayer maxJersey = new FootballPlayer("Max", "ST", 99, 100.0, false);

        assertEquals(1, minJersey.getJerseyNumber(), "Min jersey should be 1");
        assertEquals(99, maxJersey.getJerseyNumber(), "Max jersey should be 99");
        assertEquals(0.0, minJersey.getMarketValueMillion(), "Zero market value should be valid");

        maxJersey.toggleAvailability();
        assertTrue(maxJersey.isAvailable(), "Should become available after toggle");
        maxJersey.train(0.0);
        assertEquals(100.0, maxJersey.getMarketValueMillion(), "Zero training gain should be valid");

        Team emptyTeam = new Team("Empty");
        assertEquals(0.0, emptyTeam.getAverageMarketValue(), "Empty team average should be 0.0");
        assertTrue(emptyTeam.getTopScorer().isEmpty(), "Empty team top scorer should be empty");
    }

    private static void testInvalidInputs() {
        assertThrowsIllegalArgument(() -> new FootballPlayer(" ", "GK", 1, 1.0, true), "Blank name");
        assertThrowsIllegalArgument(() -> new FootballPlayer("A", " ", 1, 1.0, true), "Blank position");
        assertThrowsIllegalArgument(() -> new FootballPlayer("A", "GK", 0, 1.0, true), "Jersey 0");
        assertThrowsIllegalArgument(() -> new FootballPlayer("A", "GK", 100, 1.0, true), "Jersey 100");
        assertThrowsIllegalArgument(() -> new FootballPlayer("A", "GK", 5, -1.0, true), "Negative value");

        FootballPlayer injured = new FootballPlayer("Injured", "CB", 5, 3.0, false);
        assertThrowsIllegalState(() -> injured.train(1.0), "Unavailable player training");
        assertThrowsIllegalArgument(() -> injured.recordMatchStats(-1, 0), "Negative goals");

        Team team = new Team("Dup FC");
        FootballPlayer p1 = new FootballPlayer("P1", "CM", 6, 4.0, true);
        FootballPlayer dupJersey = new FootballPlayer("P2", "CM", 6, 5.0, true);
        team.addPlayer(p1);
        assertTrue(!team.addPlayer(dupJersey), "Duplicate jersey should be rejected");
    }

    private static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError("FAILED: " + message);
        }
    }

    private static void assertEquals(int expected, int actual, String message) {
        if (expected != actual) {
            throw new AssertionError("FAILED (" + message + "): expected " + expected + ", got " + actual);
        }
    }

    private static void assertEquals(double expected, double actual, String message) {
        if (Math.abs(expected - actual) > 1e-6) {
            throw new AssertionError("FAILED (" + message + "): expected " + expected + ", got " + actual);
        }
    }

    private static void assertEquals(Object expected, Object actual, String message) {
        if (!expected.equals(actual)) {
            throw new AssertionError("FAILED (" + message + "): expected " + expected + ", got " + actual);
        }
    }

    private static void assertThrowsIllegalArgument(Runnable action, String message) {
        try {
            action.run();
            throw new AssertionError("FAILED (expected IllegalArgumentException): " + message);
        } catch (IllegalArgumentException ignored) {
        }
    }

    private static void assertThrowsIllegalState(Runnable action, String message) {
        try {
            action.run();
            throw new AssertionError("FAILED (expected IllegalStateException): " + message);
        } catch (IllegalStateException ignored) {
        }
    }
}