package f1game.teamsFactory;

import f1game.game.FormulaTemplete;
import f1game.game.F1Driver;
import javax.swing.*;
import java.util.Objects;

public class AlfaRomeoFactory implements FormulaTeamFactory {
    @Override
    public FormulaTemplete createTeam() {
        ImageIcon teamLogo = new ImageIcon(Objects.requireNonNull(getClass().getResource("/PicturesF1TeamLogo/AlfaRomeo.png")));
        ImageIcon carModel = new ImageIcon(Objects.requireNonNull(getClass().getResource("/FormulaModels/AlfaRomeo.png")));
        ImageIcon driver1Pic = new ImageIcon(Objects.requireNonNull(getClass().getResource("/DriverProfile/GuanyuZhouProfilePicture.png")));
        ImageIcon driver2Pic = new ImageIcon(Objects.requireNonNull(getClass().getResource("/DriverProfile/ValtteriBottasProfilePicture.png")));


        FormulaTemplete team =  new FormulaTemplete("AlfaRomeo", 3,56,teamLogo, carModel,null,null);

        F1Driver driver1 = new F1Driver("Guanyu Zhou", "ZHO", "China", driver1Pic,team );
        F1Driver driver2 = new F1Driver("Valtteri Bottas", "BOT", "Finland", driver2Pic, team);

        team.setDrivers(driver1,driver2);

        return team;
    }
}