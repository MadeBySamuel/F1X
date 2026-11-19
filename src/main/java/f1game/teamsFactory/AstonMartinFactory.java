package f1game.teamsFactory;
import f1game.game.F1Driver;
import f1game.game.FormulaTemplete;
import javax.swing.*;
import java.util.Objects;


public class AstonMartinFactory implements FormulaTeamFactory {

    @Override
    public FormulaTemplete createTeam() {
        ImageIcon teamLogo = new ImageIcon(Objects.requireNonNull(getClass().getResource("/PicturesF1TeamLogo/AstonMartin.png")));
        ImageIcon carModel = new ImageIcon(Objects.requireNonNull(getClass().getResource("/FormulaModels/AstonMartin.png")));
        ImageIcon driver1Pic = new ImageIcon(Objects.requireNonNull(getClass().getResource("/DriverProfile/SebastianVettelProfilePicture.png")));
        ImageIcon driver2Pic = new ImageIcon(Objects.requireNonNull(getClass().getResource("/DriverProfile/LanceStrollProfilePicture.png")));

        FormulaTemplete team = new FormulaTemplete("Aston Martin", 4,57,teamLogo, carModel, null, null);

        F1Driver f1driver1 = new F1Driver("Sebastian Vettel", "VET", "Germany", driver1Pic, team);
        F1Driver f1driver2 = new F1Driver("Lance Stroll", "STR", "Cananda", driver2Pic, team);

        team.setDrivers(f1driver1, f1driver2);
        return team;
    }
}