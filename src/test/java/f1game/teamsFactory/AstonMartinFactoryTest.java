package f1game.teamsFactory;

import f1game.game.F1Driver;
import f1game.game.FormulaTemplete;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Jednoduchý unit test pre {@link AstonMartinFactory}.
 */
class AstonMartinFactoryTest {

    @Test
    void testCreateTeam() {
        AstonMartinFactory factory = new AstonMartinFactory();
        FormulaTemplete team = factory.createTeam();

        assertNotNull(team, "Team should not be null.");
        assertEquals("Aston Martin", team.getF1teamName(), "Team name should be Aston Martin.");
        assertEquals(4, team.getAcceleration(), "Acceleration should be 4.");
        assertEquals(57, team.getMaxSpeed(), "Max speed should be 57.");

        F1Driver driver1 = team.getDriver1();
        F1Driver driver2 = team.getDriver2();

        assertNotNull(driver1, "Driver 1 should not be null.");
        assertNotNull(driver2, "Driver 2 should not be null.");

        assertEquals("Sebastian Vettel", driver1.getName());
        assertEquals("VET", driver1.getShortname());
        assertEquals("Germany", driver1.getNationality());

        assertEquals("Lance Stroll", driver2.getName());
        assertEquals("STR", driver2.getShortname());
        assertEquals("Cananda", driver2.getNationality()); // Pozor: máš tam "Cananda", nie "Canada" v origináli!
    }
}
