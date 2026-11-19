package f1game.teamsFactory;

import f1game.game.FormulaTemplete;
import f1game.game.F1Driver;

import javax.swing.*;
import java.util.Objects;

public class HaasFactory implements FormulaTeamFactory {

    @Override
    public FormulaTemplete createTeam() {
        ImageIcon teamLogo = new ImageIcon(Objects.requireNonNull(getClass().getResource("/PicturesF1TeamLogo/Haas.png")));
        ImageIcon carModel = new ImageIcon(Objects.requireNonNull(getClass().getResource("/FormulaModels/Haas.png")));
        ImageIcon driver1Pic = new ImageIcon(Objects.requireNonNull(getClass().getResource("/DriverProfile/KevinMagnussenProfilePicture.png")));
        ImageIcon driver2Pic = new ImageIcon(Objects.requireNonNull(getClass().getResource("/DriverProfile/MickSchumacherProfilePicture.png")));

        FormulaTemplete team = new FormulaTemplete("Haas", 3, 56, teamLogo, carModel, null, null);

        F1Driver driver1 = new F1Driver("Kevin Magnussen", "MAG", "Denmark", driver1Pic, team);
        F1Driver driver2 = new F1Driver("Mick Schumacher", "MSC", "Germany", driver2Pic, team);

        team.setDrivers(driver1, driver2);

        return team;
    }
}
