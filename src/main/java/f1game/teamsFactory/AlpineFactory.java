package f1game.teamsFactory;

import f1game.game.FormulaTemplete;
import f1game.game.F1Driver;

import javax.swing.*;
import java.util.Objects;

public class AlpineFactory implements FormulaTeamFactory {

    @Override
    public FormulaTemplete createTeam() {
        ImageIcon teamLogo = new ImageIcon(Objects.requireNonNull(getClass().getResource("/PicturesF1TeamLogo/Alpine.png")));
        ImageIcon carModel = new ImageIcon(Objects.requireNonNull(getClass().getResource("/FormulaModels/Alpine.png")));
        ImageIcon driver1Pic = new ImageIcon(Objects.requireNonNull(getClass().getResource("/DriverProfile/EstebanOconProfilePicture.png")));
        ImageIcon driver2Pic = new ImageIcon(Objects.requireNonNull(getClass().getResource("/DriverProfile/FernandoAlonsoProfilePicture.png")));

        FormulaTemplete team = new FormulaTemplete("Alpine", 4, 52, teamLogo, carModel, null, null);

        F1Driver driver1 = new F1Driver("Esteban Ocon", "OCO", "France", driver1Pic, team);
        F1Driver driver2 = new F1Driver("Fernando Alonso", "ALO", "Spain", driver2Pic, team);

        team.setDrivers(driver1, driver2);

        return team;
    }
}
