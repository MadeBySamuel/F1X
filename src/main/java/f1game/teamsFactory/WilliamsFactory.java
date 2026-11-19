package f1game.teamsFactory;

import f1game.game.F1Driver;
import f1game.game.FormulaTemplete;
import javax.swing.*;
import java.util.Objects;

public class WilliamsFactory implements FormulaTeamFactory {
    @Override
    public FormulaTemplete createTeam() {
        ImageIcon teamLogo = new ImageIcon(Objects.requireNonNull(getClass().getResource("/PicturesF1TeamLogo/Williams.png")));
        ImageIcon carModel = new ImageIcon(Objects.requireNonNull(getClass().getResource("/FormulaModels/Williams.png")));
        ImageIcon driver1Pic = new ImageIcon(Objects.requireNonNull(getClass().getResource("/DriverProfile/AlexAlbonProfilePicture.png")));
        ImageIcon driver2Pic = new ImageIcon(Objects.requireNonNull(getClass().getResource("/DriverProfile/NicholasLatifiProfilePicture.png")));

        FormulaTemplete team = new FormulaTemplete("Williams", 3, 42, teamLogo, carModel, null, null);

        F1Driver driver1 = new F1Driver("Alex Albon", "ALB", "Great Britain", driver1Pic, team);
        F1Driver driver2 = new F1Driver("Nicholas Latifi", "LAT", "Canada", driver2Pic, team);

        team.setDrivers(driver1, driver2);
        return team;
    }
}