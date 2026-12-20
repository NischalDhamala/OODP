package Workshop3;

public class q11 {
    public static void main(String[] args) {
        NDCompetitor c = new AdvancedCompetitor(11, new Name("Lamine", "Y"), "Spain", new double[]{95, 96, 97});
        ((AdvancedCompetitor) c).extraTraining();
    }
}