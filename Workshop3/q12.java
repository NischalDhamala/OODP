package Workshop3;

import java.util.ArrayList;

public class q12 {
    public static void main(String[] args) {
        ArrayList<Competitor> list = new ArrayList<>();
        list.add(new ArcheryCompetitor("Anjal", 88.0, 12));
        list.add(new EsportsCompetitor("Nischal", 94.0, "eFootball"));
        list.add(new ShootingCompetitor("Bikash", 91.5, 50.0));

        for (Competitor c : list) {
            if (c instanceof ArcheryCompetitor) {
                ((ArcheryCompetitor) c).aimBow();
            } else if (c instanceof EsportsCompetitor) {
                System.out.println(((EsportsCompetitor) c).getGamePlayed());
            } else if (c instanceof ShootingCompetitor) {
                ((ShootingCompetitor) c).reloadRifle();
            }
        }
    }
}