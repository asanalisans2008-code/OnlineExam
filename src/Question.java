import java.util.Objects;

// Abstract parent for all kinds of questions
public abstract class Question {
    private final String text; // never changes, so it is safe to use in equals()
    private int points;

    public Question(String text, int points) {
        if (text == null || text.isBlank()) {
            throw new IllegalArgumentException("Question text cannot be empty");
        }
        this.text = text;
        setPoints(points);
    }

    public String getText() {
        return text;
    }

    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        if (points <= 0) {
            throw new IllegalArgumentException("Points must be positive");
        }
        this.points = points;
    }

    // Each kind of question checks the answer in its own way
    public abstract boolean isCorrect(String answer);

    public abstract String getType();

    @Override
    public String toString() {
        return "[" + getType() + "] " + text + " (" + points + " points)";
    }

    // Two questions are equal if they have the same class and the same text
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Question other = (Question) obj;
        return text.equals(other.text);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), text);
    }
}
