package Workshop3;

class BeginnerCompetitor extends NDCompetitor {
    public BeginnerCompetitor(int id, Name name, String country, double[] scores) {
        super(id, name, "Beginner", country, scores);
    }

    @Override
    public double getOverallScore() {
        return super.getOverallScore() * 0.8;
    }
}

class IntermediateCompetitor extends NDCompetitor {
    public IntermediateCompetitor(int id, Name name, String country, double[] scores) {
        super(id, name, "Intermediate", country, scores);
    }

    @Override
    public double getOverallScore() {
        return super.getOverallScore() * 0.9;
    }
}

class AdvancedCompetitor extends NDCompetitor {
    public AdvancedCompetitor(int id, Name name, String country, double[] scores) {
        super(id, name, "Advanced", country, scores);
    }

    @Override
    public double getOverallScore() {
        return super.getOverallScore() * 1.0;
    }

    public void extraTraining() {
        System.out.println(getName() + " doing extra advanced training.");
    }
}

public class q4 {
    public static void main(String[] args) {
        double[] scores = {80, 90, 85};
        BeginnerCompetitor b = new BeginnerCompetitor(1, new Name("Aarav", "KC"), "Nepal", scores);
        IntermediateCompetitor i = new IntermediateCompetitor(2, new Name("Sita", "Rai"), "Nepal", scores);
        AdvancedCompetitor a = new AdvancedCompetitor(3, new Name("Nischal", "Dhamala"), "Nepal", scores);

        System.out.println("Beginner: " + b.getOverallScore());
        System.out.println("Intermediate: " + i.getOverallScore());
        System.out.println("Advanced: " + a.getOverallScore());
    }
}