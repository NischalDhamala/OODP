package Workshop3;

public class q13 {
    public static void main(String[] args) {
        Competitor c = new EsportsCompetitor("Nischal", 96.0, "PUBG Mobile");

        if (c instanceof EsportsCompetitor) {
            EsportsCompetitor ec = (EsportsCompetitor) c;
            System.out.println("Game: " + ec.getGamePlayed());
        }
    }
}