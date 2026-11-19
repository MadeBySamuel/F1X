package f1game.teamsFactory;

import f1game.game.F1Driver;
import f1game.game.FormulaTemplete;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class McLarenFactoryTest {

    @Test
    void testCreateTeam() {
        McLarenFactory factory = new McLarenFactory();
        FormulaTemplete team = factory.createTeam();

        assertNotNull(team, "Team should not be null.");
        assertEquals("McLaren", team.getF1teamName(), "Team name should be McLaren.");
        assertEquals(5, team.getAcceleration(), "Acceleration should be 5.");
        assertEquals(60, team.getMaxSpeed(), "Max speed should be 60.");

        F1Driver driver1 = team.getDriver1();
        F1Driver driver2 = team.getDriver2();

        assertNotNull(driver1, "Driver 1 should not be null.");
        assertNotNull(driver2, "Driver 2 should not be null.");

        assertEquals("Lando Norris", driver1.getName());
        assertEquals("NOR", driver1.getShortname());
        assertEquals("United Kingdom", driver1.getNationality());

        assertEquals("Daniel Ricciardo", driver2.getName());
        assertEquals("RIC", driver2.getShortname());
        assertEquals("Australia", driver2.getNationality());
    }

}