package f1game.game;

/**
 * Trieda RaceTrack reprezentuje F1 trať - dlzka, pocet kruhov, krajinu
 */

public class RaceTrack {
    private String trackName;
    private float length;
    private int laps;
    private String country;
    private String backgroundImagePath;


    private final int startX;
    private final int startY;

    private final float startAngle;

    public RaceTrack(String trackName, String country, float length, int laps, String backgroundImagePath, float startAngle, int startX, int startY) {
        this.trackName = trackName;
        this.country = country;
        this.length = length;
        this.laps = laps;
        this.backgroundImagePath = backgroundImagePath;
        this.startAngle = startAngle;
        this.startX = startX;
        this.startY = startY;
    }


    public String getTrackName() {
        return trackName;
    }
    public void setTrackName(String trackName) {
        this.trackName = trackName;
    }
    public String getCountry() {
        return country;
    }
    public void setCountry(String country) {
        this.country = country;
    }
    public float getLength() {
        return length;
    }
    public void setLength(int length) {
        this.length = length;
    }
    public int getLaps() {
        return laps;
    }
    public void setLaps(int laps) {
        this.laps = laps;
    }


    public String getBackgroundImagePath() {
        return backgroundImagePath;
    }

    public void setBackgroundImagePath(String backgroundImagePath) {
        this.backgroundImagePath = backgroundImagePath;
    }

    public int getStartX() {
        return startX;
    }

    public int getStartY() {
        return startY;
    }

    public float getStartAngle() {
        return startAngle;
    }

    public void setLength(float length) {
        this.length = length;
    }


}
