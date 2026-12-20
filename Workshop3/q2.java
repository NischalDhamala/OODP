package Workshop3;

class ValidatedCompetitor {
    private int competitorID;
    private String level;

    public ValidatedCompetitor(int competitorID, String level) {
        setCompetitorID(competitorID);
        setLevel(level);
    }

    public int getCompetitorID() { return competitorID; }

    public void setCompetitorID(int competitorID) {
        if (competitorID < 0) {
            System.out.println("Invalid ID: competitorID cannot be negative.");
        } else {
            this.competitorID = competitorID;
        }
    }

    public String getLevel() { return level; }

    public void setLevel(String level) {
        if (level.equals("Beginner") || level.equals("Intermediate") || level.equals("Advanced")) {
            this.level = level;
        } else {
            System.out.println("Invalid level.");
        }
    }
}

public class q2 {
    public static void main(String[] args) {
        ValidatedCompetitor vc = new ValidatedCompetitor(10, "Beginner");
        vc.setCompetitorID(-1);
        vc.setLevel("Master");
        System.out.println("ID: " + vc.getCompetitorID() + ", Level: " + vc.getLevel());
    }
}