// The candidate answers "true" or "false"
public class TrueFalseQuestion extends Question {
    private boolean correctAnswer;

    public TrueFalseQuestion(String text, boolean correctAnswer, int points) {
        super(text, points);
        this.correctAnswer = correctAnswer;
    }

    @Override
    public boolean isCorrect(String answer) {
        return answer != null && answer.trim().equalsIgnoreCase(String.valueOf(correctAnswer));
    }

    @Override
    public String getType() {
        return "True/False";
    }
}
