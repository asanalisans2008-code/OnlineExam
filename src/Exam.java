import java.util.ArrayList;

public class Exam {
    private String title;
    private ArrayList<Question> questions;

    public Exam(String title) {
        this.title = title;
        this.questions = new ArrayList<>();
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public ArrayList<Question> getQuestions() {
        return questions;
    }

    public void setQuestions(ArrayList<Question> questions) {
        this.questions = questions;
    }

    public void addQuestion(Question question) {
        questions.add(question);
    }

    // Sum of points for all questions
    public int getMaxScore() {
        int sum = 0;
        for (Question question : questions) {
            sum = sum + question.getPoints();
        }
        return sum;
    }

    // Checks the candidate's answers and gives points for the correct ones.
    // There must be one answer for each question, in the same order.
    public void checkAnswers(Candidate candidate, String[] answers) {
        candidate.setScore(0);
        for (int i = 0; i < questions.size(); i++) {
            Question question = questions.get(i);
            if (question.isCorrect(answers[i])) {
                candidate.addPoints(question.getPoints());
            }
        }
    }

    @Override
    public String toString() {
        return "Exam: " + title + ", questions: " + questions.size()
                + ", max score: " + getMaxScore();
    }
}
