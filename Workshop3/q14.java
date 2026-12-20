package Workshop3;

public class q14 {
    public static void main(String[] args) {
        Competitor c = new ArcheryCompetitor("Aarav", 82.0, 8);

        try {
            EsportsCompetitor ec = (EsportsCompetitor) c;
            System.out.println(ec.getGamePlayed());
        } catch (ClassCastException e) {
            System.out.println("ClassCastException caught: " + e.getMessage());
        }
    }
}