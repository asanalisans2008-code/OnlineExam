import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

// Data pool: stores questions and candidates, and can filter, search and sort them
public class Exam {
    private final String title;
    private final Examiner examiner;
    private final List<Question> questions;
    private final List<Candidate> candidates;

    public Exam(String title, Examiner examiner) {
        this.title = title;
        this.examiner = examiner;
        this.questions = new ArrayList<>();
        this.candidates = new ArrayList<>();
    }

    public String getTitle() {
        return title;
    }

    public Examiner getExaminer() {
        return examiner;
    }

    // Returns a copy, so nobody can change the original list from outside
    public List<Question> getQuestions() {
        return new ArrayList<>(questions);
    }

    public List<Candidate> getCandidates() {
        return new ArrayList<>(candidates);
    }

    // contains() uses equals(), so the same question is not added twice
    public boolean addQuestion(Question question) {
        if (questions.contains(question)) {
            return false;
        }
        questions.add(question);
        return true;
    }

    public boolean addCandidate(Candidate candidate) {
        if (candidates.contains(candidate)) {
            return false;
        }
        candidates.add(candidate);
        return true;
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
        if (answers.length != questions.size()) {
            throw new IllegalArgumentException("There must be one answer for each question");
        }
        candidate.resetScore();
        for (int i = 0; i < questions.size(); i++) {
            Question question = questions.get(i);
            // Polymorphism: Java calls isCorrect() of the real question class
            if (question.isCorrect(answers[i])) {
                candidate.addPoints(question.getPoints());
            }
        }
    }

    // ---------- Filtering ----------

    public List<Question> filterQuestionsByType(String type) {
        List<Question> result = new ArrayList<>();
        for (Question question : questions) {
            if (question.getType().equalsIgnoreCase(type)) {
                result.add(question);
            }
        }
        return result;
    }

    public List<Candidate> filterCandidatesByMinScore(int minScore) {
        List<Candidate> result = new ArrayList<>();
        for (Candidate candidate : candidates) {
            if (candidate.getScore() >= minScore) {
                result.add(candidate);
            }
        }
        return result;
    }

    // ---------- Searching ----------

    public List<Question> searchQuestions(String keyword) {
        List<Question> result = new ArrayList<>();
        for (Question question : questions) {
            if (question.getText().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(question);
            }
        }
        return result;
    }

    // Returns null if there is no candidate with this id
    public Candidate findCandidateById(int id) {
        for (Candidate candidate : candidates) {
            if (candidate.getId() == id) {
                return candidate;
            }
        }
        return null;
    }

    // ---------- Sorting (returns a new list, the original order is not changed) ----------

    // From the smallest number of points to the biggest
    public List<Question> sortQuestionsByPoints() {
        List<Question> result = new ArrayList<>(questions);
        result.sort(Comparator.comparingInt(Question::getPoints));
        return result;
    }

    // From the best score to the worst
    public List<Candidate> sortCandidatesByScore() {
        List<Candidate> result = new ArrayList<>(candidates);
        result.sort(Comparator.comparingInt(Candidate::getScore).reversed());
        return result;
    }

    public List<Candidate> sortCandidatesByName() {
        List<Candidate> result = new ArrayList<>(candidates);
        result.sort(Comparator.comparing(Candidate::getName));
        return result;
    }

    @Override
    public String toString() {
        return "Exam: " + title + ", questions: " + questions.size()
                + ", candidates: " + candidates.size() + ", max score: " + getMaxScore();
    }

    // Two exams are equal if they have the same title and the same examiner
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Exam other = (Exam) obj;
        return title.equals(other.title) && examiner.equals(other.examiner);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, examiner);
    }
}
