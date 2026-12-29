public class Candidate extends Person {
    private int score;

    // A new candidate always starts with 0 points
    public Candidate(int id, String name) {
        super(id, name);
        this.score = 0;
    }

    public int getScore() {
        return score;
    }

    public void resetScore() {
        score = 0;
    }

    public void addPoints(int points) {
        if (points < 0) {
            throw new IllegalArgumentException("Points cannot be negative");
        }
        score = score + points;
    }

    // Compares this candidate with another one by score
    public boolean isBetterThan(Candidate other) {
        return score > other.getScore();
    }

    @Override
    public String getRole() {
        return "Candidate";
    }

    @Override
    public String toString() {
        return super.toString() + ", score: " + score;
    }
}
