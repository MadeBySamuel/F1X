package f1game.teamsFactory;

import f1game.game.FormulaTemplete;
import f1game.game.F1Driver;
import javax.swing.*;
import java.util.Objects;

public class AlphaTauriFactory implements FormulaTeamFactory {
    @Override
    public FormulaTemplete createTeam() {
        ImageIcon teamLogo = new ImageIcon(Objects.requireNonNull(getClass().getResource("/PicturesF1TeamLogo/AlphaTauri.png")));
        ImageIcon carModel = new ImageIcon(Objects.requireNonNull(getClass().getResource("/FormulaModels/AlphaTauri.png")));
        ImageIcon driver1Pic = new ImageIcon(Objects.requireNonNull(getClass().getResource("/DriverProfile/PierreGaslyProfilePicture.png")));
        ImageIcon driver2Pic = new ImageIcon(Objects.requireNonNull(getClass().getResource("/DriverProfile/YukiTsunodaProfilePicture.png")));

        FormulaTemplete team = new FormulaTemplete("Alpha Tauri", 3, 54, teamLogo,carModel,null,null);
        F1Driver driver1 = new F1Driver("Pierre Gasly", "GAS", "France", driver1Pic, team);
        F1Driver driver2 = new F1Driver("Yuki Tsunoda", "TSU", "Japan", driver2Pic, team);

        team.setDrivers(driver1, driver2);

        return team;
    }
}
