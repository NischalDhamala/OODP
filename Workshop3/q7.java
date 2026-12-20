package Workshop3;

class FinalCompetitor {
    private final int competitorID;

    public FinalCompetitor(int competitorID) {
        this.competitorID = competitorID;
    }

    public int getCompetitorID() { return competitorID; }

    // public void changeID(int id) { this.competitorID = id; } // Compilation error
}

class CompetitionRules {
    public final void displayRules() {
        System.out.println("Fair play required.");
    }
}

class SubRules extends CompetitionRules {
    // @Override
    // public void displayRules() {} // Compilation error: cannot override final method
}

public class q7 {
    public static void main(String[] args) {
        FinalCompetitor fc = new FinalCompetitor(77);
        System.out.println("ID: " + fc.getCompetitorID());
        new CompetitionRules().displayRules();
    }
}