package f1game.teamsFactory;

import f1game.game.F1Driver;
import f1game.game.FormulaTemplete;
import javax.swing.*;
import java.util.Objects;

public class RedBullFactory implements FormulaTeamFactory {
    @Override
    public FormulaTemplete createTeam() {
        ImageIcon teamLogo = new ImageIcon(Objects.requireNonNull(getClass().getResource("/PicturesF1TeamLogo/RedBull.png")));
        ImageIcon carModel = new ImageIcon(Objects.requireNonNull(getClass().getResource("/FormulaModels/RedBull.png")));
        ImageIcon driver1Pic = new ImageIcon(Objects.requireNonNull(getClass().getResource("/DriverProfile/MaxVerstappenProfilePicture.png")));
        ImageIcon driver2Pic = new ImageIcon(Objects.requireNonNull(getClass().getResource("/DriverProfile/SergioPerezProfilePicture.png")));

        FormulaTemplete team = new FormulaTemplete("Red Bull", 5, 62, teamLogo, carModel, null, null);

        F1Driver driver1 = new F1Driver("Max Verstappen", "VER", "Netherlands", driver1Pic, team);
        F1Driver driver2 = new F1Driver("Sergio Perez", "PER", "Mexico", driver2Pic, team);

        team.setDrivers(driver1, driver2);


        return team;
    }
}