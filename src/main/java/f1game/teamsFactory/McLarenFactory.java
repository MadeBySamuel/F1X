package f1game.teamsFactory;
import f1game.game.F1Driver;
import f1game.game.FormulaTemplete;

import javax.swing.*;
import java.util.Objects;
public class McLarenFactory implements FormulaTeamFactory {

    public FormulaTemplete createTeam() {

        ImageIcon teamLogo = new ImageIcon(Objects.requireNonNull(getClass().getResource("/PicturesF1TeamLogo/McLaren.png")));
        ImageIcon carModel = new ImageIcon(Objects.requireNonNull(getClass().getResource("/FormulaModels/McLaren.png")));
        ImageIcon driver1Pic = new ImageIcon(Objects.requireNonNull(getClass().getResource("/DriverProfile/LandoNorrisProfilePicture.png")));
        ImageIcon driver2Pic = new ImageIcon(Objects.requireNonNull(getClass().getResource("/DriverProfile/DanielRicciardoProfilePicture.png")));

        FormulaTemplete team = new FormulaTemplete("McLaren", 5,60,teamLogo, carModel, null, null);

        F1Driver driver1 = new F1Driver("Lando Norris", "NOR", "United Kingdom", driver1Pic, team);
        F1Driver driver2 = new F1Driver("Daniel Ricciardo", "RIC", "Australia", driver2Pic, team);

        team.setDrivers(driver1, driver2);

        return team;
    }
}