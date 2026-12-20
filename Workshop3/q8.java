package Workshop3;

public class q8 {
    public static void main(String[] args) {
        NDCompetitor c = new AdvancedCompetitor(8, new Name("Pedri", "G"), "Spain", new double[]{90, 92, 94});
        System.out.println(c.getOverallScore());
        // c.extraTraining(); // Compilation error: not defined in parent type
    }
}