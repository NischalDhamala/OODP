package Workshop3;

class OverloadedScore {
    private String level;
    private double[] scores;

    public OverloadedScore(String level, double[] scores) {
        this.level = level;
        this.scores = scores;
    }

    public double getOverallScore() {
        double sum = 0;
        for (double s : scores) sum += s;
        return sum / scores.length;
    }

    public double getOverallScore(boolean weighted) {
        double avg = getOverallScore();
        if (!weighted) return avg;

        return switch (level) {
            case "Beginner" -> avg * 0.8;
            case "Intermediate" -> avg * 0.9;
            case "Advanced" -> avg * 1.0;
            default -> avg;
        };
    }
}

public class q6 {
    public static void main(String[] args) {
        OverloadedScore os = new OverloadedScore("Intermediate", new double[]{80, 90, 100});
        System.out.println("Average: " + os.getOverallScore());
        System.out.println("Weighted: " + os.getOverallScore(true));
    }
}