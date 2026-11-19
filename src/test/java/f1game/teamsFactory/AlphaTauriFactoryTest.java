package f1game.teamsFactory;

import f1game.game.F1Driver;
import f1game.game.FormulaTemplete;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Jednoduchý unit test pre {@link AlphaTauriFactory}.
 */
class AlphaTauriFactoryTest {

    @Test
    void testCreateTeam() {
        AlphaTauriFactory factory = new AlphaTauriFactory();
        FormulaTemplete team = factory.createTeam();

        assertNotNull(team, "Team should not be null.");
        assertEquals("Alpha Tauri", team.getF1teamName(), "Team name should be AlphaTauri.");
        assertEquals(3, team.getAcceleration(), "Acceleration should be 3.");
        assertEquals(54, team.getMaxSpeed(), "Max speed should be 56.");

        F1Driver driver1 = team.getDriver1();
        F1Driver driver2 = team.getDriver2();

        assertNotNull(driver1, "Driver 1 should not be null.");
        assertNotNull(driver2, "Driver 2 should not be null.");

        assertEquals("Pierre Gasly", driver1.getName());
        assertEquals("GAS", driver1.getShortname());
        assertEquals("France", driver1.getNationality());

        assertEquals("Yuki Tsunoda", driver2.getName());
        assertEquals("TSU", driver2.getShortname());
        assertEquals("Japan", driver2.getNationality());
    }
}
