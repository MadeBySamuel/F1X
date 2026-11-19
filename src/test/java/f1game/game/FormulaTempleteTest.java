package f1game.game;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import javax.swing.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Jednoduchý unit test pre {@link FormulaTemplete}.
 */
class FormulaTempleteTest {

    private FormulaTemplete team;
    private ImageIcon mockLogo;
    private ImageIcon mockCarModel;
    private F1Driver mockDriver1;
    private F1Driver mockDriver2;

    @BeforeEach
    void setUp() {
        mockLogo = new ImageIcon();
        mockCarModel = new ImageIcon();
        mockDriver1 = new F1Driver("Driver One", "D1", "CountryA", null, null);
        mockDriver2 = new F1Driver("Driver Two", "D2", "CountryB", null, null);

        team = new FormulaTemplete(
                " F1 Team",
                5.0,
                300.0,
                mockLogo,
                mockCarModel,
                mockDriver1,
                mockDriver2
        );
    }

    @Test
    void testConstructorAndGetters() {
        assertEquals(" F1 Team", team.getF1teamName());
        assertEquals(5.0, team.getAcceleration());
        assertEquals(300.0, team.getMaxSpeed());
        assertEquals(mockLogo, team.getTeamLogo());
        assertEquals(mockCarModel, team.getCarModel());
        assertEquals(mockDriver1, team.getDriver1());
        assertEquals(mockDriver2, team.getDriver2());
    }

    @Test
    void testSetAcceleration() {
        team.setAcceleration(8.5);
        assertEquals(8.5, team.getAcceleration());
    }

    @Test
    void testSetMaxSpeed() {
        team.setMaxSpeed(350);
        assertEquals(350.0, team.getMaxSpeed());
    }

    @Test
    void testSetDrivers() {
        F1Driver newDriver1 = new F1Driver("New Driver One", "ND1", "CountryX", null, null);
        F1Driver newDriver2 = new F1Driver("New Driver Two", "ND2", "CountryY", null, null);

        team.setDrivers(newDriver1, newDriver2);

        assertEquals(newDriver1, team.getDriver1());
        assertEquals(newDriver2, team.getDriver2());
    }
}
