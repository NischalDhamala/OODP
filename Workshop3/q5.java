package Workshop3;

public class q5 {
    public static void main(String[] args) {
        NDCompetitor c = new AdvancedCompetitor(3, new Name("Nischal", "Dhamala"), "Nepal", new double[]{80, 90, 85});
        System.out.println(c.getOverallScore());
    }
}