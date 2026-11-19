package f1game.teamsFactory;

import f1game.game.F1Driver;
import f1game.game.FormulaTemplete;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RedBullFactoryTest {


    @Test
    void testCreateTeam() {
        RedBullFactory factory = new RedBullFactory();
        FormulaTemplete team = factory.createTeam();

        assertNotNull(team, "Team should not be null.");
        assertEquals("Red Bull", team.getF1teamName(), "Team name should be RedBull.");
        assertEquals(5, team.getAcceleration(), "Acceleration should be 5.");
        assertEquals(62, team.getMaxSpeed(), "Max speed should be 62.");

        F1Driver driver1 = team.getDriver1();
        F1Driver driver2 = team.getDriver2();

        assertNotNull(driver1, "Driver 1 should not be null.");
        assertNotNull(driver2, "Driver 2 should not be null.");

        assertEquals("Max Verstappen", driver1.getName());
        assertEquals("VER", driver1.getShortname());
        assertEquals("Netherlands", driver1.getNationality());

        assertEquals("Sergio Perez", driver2.getName());
        assertEquals("PER", driver2.getShortname());
        assertEquals("Mexico", driver2.getNationality());
    }


}