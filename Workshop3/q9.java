package Workshop3;

class Competitor {
    protected String name;
    protected double score;

    public Competitor(String name, double score) {
        this.name = name;
        this.score = score;
    }

    public double getOverallScore() { return score; }

    public String getFullDetails() {
        return name + " - Score: " + getOverallScore();
    }
}

class ArcheryCompetitor extends Competitor {
    private int arrowsShot;

    public ArcheryCompetitor(String name, double score, int arrowsShot) {
        super(name, score);
        this.arrowsShot = arrowsShot;
    }

    @Override
    public double getOverallScore() {
        return score + arrowsShot * 0.5;
    }

    public void aimBow() {
        System.out.println(name + " aiming bow.");
    }
}

public class q9 {
    public static void main(String[] args) {
        Competitor c = new ArcheryCompetitor("Robin", 85.0, 10);
        System.out.println(c.getOverallScore());
        // c.aimBow(); // Compilation error: not defined in Competitor
    }
}