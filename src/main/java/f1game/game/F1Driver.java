package f1game.game;

import javax.swing.*;

/**
 * Trieda F1Driver reprezentuje jazdca v F1.
 * Uchováva informácie o mene, skrátenom mene, ktore sa nasledne použije na leaderboard a národnosti jazdca.
 */

public class F1Driver {
    String name;
    String shortname;
    String nationality;
    ImageIcon driverPicture;


    private final FormulaTemplete team;


    public F1Driver(String name, String shortname, String nationality, ImageIcon driverPicture, FormulaTemplete team)
    {
        this.name = name;
        this.shortname = shortname;
        this.nationality = nationality;
        this.driverPicture = driverPicture;
        this.team = team;
    }

    public ImageIcon getDriverPicture() { return driverPicture;}

    public String getName(){
        return name;
    }
    public String getShortname(){
        return shortname;
    }
    public String getNationality(){
        return nationality;
    }

    public void setName(String name){
         this.name = name;
    }
    public void setShortname(String shortname){
         this.shortname = shortname;
    }

    public void setNationality(String nationality){
         this.nationality = nationality;
    }

    public FormulaTemplete getTeam() {
        return team;
    }
}
