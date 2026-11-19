package f1game.teamsFactory;

import f1game.game.F1Driver;
import f1game.game.FormulaTemplete;
import javax.swing.*;
import java.util.Objects;

public class MercedesFactory implements FormulaTeamFactory {
    @Override
    public FormulaTemplete createTeam() {
        ImageIcon teamLogo = new ImageIcon(Objects.requireNonNull(getClass().getResource("/PicturesF1TeamLogo/Mercedes.png")));
        ImageIcon carModel = new ImageIcon(Objects.requireNonNull(getClass().getResource("/FormulaModels/Mercedes.png")));
        ImageIcon driver1Pic = new ImageIcon(Objects.requireNonNull(getClass().getResource("/DriverProfile/LewisHamiltonProfilePicture.png")));
        ImageIcon driver2Pic = new ImageIcon(Objects.requireNonNull(getClass().getResource("/DriverProfile/GeorgeRusselProfilePicture.png")));

        FormulaTemplete team = new FormulaTemplete("Mercedes", 5, 58, teamLogo, carModel, null, null);

        F1Driver driver1 = new F1Driver("Lewis Hamilton", "HAM", "Great Britain", driver1Pic, team);
        F1Driver driver2 = new F1Driver("George Russell", "RUS", "Great Britain", driver2Pic, team);

        team.setDrivers(driver1, driver2);

        return team;
    }
}