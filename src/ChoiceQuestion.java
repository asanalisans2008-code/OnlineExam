// The candidate types the number of an option: 1, 2, 3...
public class ChoiceQuestion extends Question {
    private String[] options;
    private int correctOption;

    public ChoiceQuestion(String text, String[] options, int correctOption, int points) {
        super(text, points);
        if (correctOption < 1 || correctOption > options.length) {
            throw new IllegalArgumentException("There is no option " + correctOption);
        }
        this.options = options.clone();
        this.correctOption = correctOption;
    }

    @Override
    public boolean isCorrect(String answer) {
        return answer != null && answer.trim().equals(String.valueOf(correctOption));
    }

    @Override
    public String getType() {
        return "Choice";
    }

    // Adds the list of options to the text from the parent class
    @Override
    public String toString() {
        String result = super.toString();
        for (int i = 0; i < options.length; i++) {
            result = result + " " + (i + 1) + ") " + options[i];
        }
        return result;
    }
}
