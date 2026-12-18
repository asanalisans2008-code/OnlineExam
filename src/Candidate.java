public class Candidate {
    private int id;
    private String name;
    private int score;

    // A new candidate always starts with 0 points
    public Candidate(int id, String name) {
        this.id = id;
        this.name = name;
        this.score = 0;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public void addPoints(int points) {
        score = score + points;
    }

    // Compares this candidate with another one by score
    public boolean isBetterThan(Candidate other) {
        return score > other.getScore();
    }

    @Override
    public String toString() {
        return "Candidate #" + id + " " + name + ", score: " + score;
    }
}
