package Workshop3;

class Name {
    private String firstName;
    private String lastName;

    public Name(String firstName, String lastName) {
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }

    @Override
    public String toString() { return firstName + " " + lastName; }
}

class NDCompetitor {
    private int competitorID;
    private Name name;
    private String level;
    private String country;
    private double[] scores;

    public NDCompetitor(int competitorID, Name name, String level, String country, double[] scores) {
        setCompetitorID(competitorID);
        this.name = name;
        setLevel(level);
        this.country = country;
        this.scores = scores;
    }

    public int getCompetitorID() { return competitorID; }

    public void setCompetitorID(int competitorID) {
        if (competitorID < 0) {
            System.out.println("Invalid ID: competitorID cannot be negative.");
        } else {
            this.competitorID = competitorID;
        }
    }

    public Name getName() { return name; }
    public void setName(Name name) { this.name = name; }

    public String getLevel() { return level; }

    public void setLevel(String level) {
        if (level.equals("Beginner") || level.equals("Intermediate") || level.equals("Advanced")) {
            this.level = level;
        } else {
            System.out.println("Invalid level: must be Beginner, Intermediate, or Advanced.");
        }
    }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public double[] getScores() { return scores; }

    public double getOverallScore() {
        if (scores == null || scores.length == 0) return 0.0;
        double sum = 0;
        for (double s : scores) sum += s;
        return sum / scores.length;
    }
}

public class q1 {
    public static void main(String[] args) {
        NDCompetitor comp = new NDCompetitor(
            101,
            new Name("Nischal", "Dhamala"),
            "Intermediate",
            "Nepal",
            new double[]{80, 90, 85}
        );

        System.out.println(comp.getName() + " | Score: " + comp.getOverallScore());
        comp.setLevel("Advanced");
        comp.setCompetitorID(-5);
        comp.setLevel("Pro");
    }
}