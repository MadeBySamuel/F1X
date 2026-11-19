package f1game.teamsFactory;
import f1game.game.F1Driver;
import f1game.game.FormulaTemplete;
import javax.swing.*;
import java.util.Objects;
public class FerrariFactory implements FormulaTeamFactory {

    @Override
    public FormulaTemplete createTeam(){
        ImageIcon teamLogo = new ImageIcon(Objects.requireNonNull(getClass().getResource("/PicturesF1TeamLogo/Ferrari.png")));
        ImageIcon carModel = new ImageIcon(Objects.requireNonNull(getClass().getResource("/FormulaModels/Ferrari.png")));
        ImageIcon driver1Pic = new ImageIcon(Objects.requireNonNull(getClass().getResource("/DriverProfile/CharlesLeclercProfilePicture.png")));
        ImageIcon driver2Pic = new ImageIcon(Objects.requireNonNull(getClass().getResource("/DriverProfile/CarlosSainzProfilePicture.png")));


        FormulaTemplete team = new FormulaTemplete("Ferrari", 5,52,teamLogo, carModel, null, null);

        F1Driver f1driver1 = new F1Driver("Charles Leclerc", "LEC", "Monaco", driver1Pic, team);
        F1Driver f1driver2 = new F1Driver("Carlos Sainz", "SAI", "Spain", driver2Pic, team);

        team.setDrivers(f1driver1, f1driver2);

        return team;
    }

}