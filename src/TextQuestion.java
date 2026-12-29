// The candidate types the answer
public class TextQuestion extends Question {
    private String correctAnswer;

    public TextQuestion(String text, String correctAnswer, int points) {
        super(text, points);
        this.correctAnswer = correctAnswer;
    }

    // Checks the answer, ignoring upper/lower case and extra spaces
    @Override
    public boolean isCorrect(String answer) {
        return answer != null && correctAnswer.equalsIgnoreCase(answer.trim());
    }

    @Override
    public String getType() {
        return "Text";
    }
}
