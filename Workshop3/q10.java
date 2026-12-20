package Workshop3;

import java.util.ArrayList;

class EsportsCompetitor extends Competitor {
    private String gamePlayed;

    public EsportsCompetitor(String name, double score, String gamePlayed) {
        super(name, score);
        this.gamePlayed = gamePlayed;
    }

    @Override
    public String getFullDetails() {
        return "Esports " + super.getFullDetails() + " | Game: " + gamePlayed;
    }

    public String getGamePlayed() { return gamePlayed; }
}

class ShootingCompetitor extends Competitor {
    private double distance;

    public ShootingCompetitor(String name, double score, double distance) {
        super(name, score);
        this.distance = distance;
    }

    @Override
    public String getFullDetails() {
        return "Shooting " + super.getFullDetails() + " | Distance: " + distance + "m";
    }

    public void reloadRifle() {
        System.out.println(name + " reloading rifle.");
    }
}

public class q10 {
    public static void main(String[] args) {
        ArrayList<Competitor> list = new ArrayList<>();
        list.add(new ArcheryCompetitor("Anjal", 88.0, 12));
        list.add(new EsportsCompetitor("Nischal", 94.0, "Valorant"));
        list.add(new ShootingCompetitor("Bikash", 91.5, 50.0));

        for (Competitor c : list) {
            System.out.println(c.getFullDetails());
        }
    }
}