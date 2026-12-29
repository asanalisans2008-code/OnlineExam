import java.util.List;

public class Main {
    public static void main(String[] args) {
        Examiner examiner = new Examiner(1, "Marat", "Programming");
        Exam exam = new Exam("Java Basics", examiner);

        // Different kinds of questions are stored in one list
        exam.addQuestion(new TextQuestion("Which keyword creates an object in Java?", "new", 30));
        exam.addQuestion(new ChoiceQuestion("Which type stores whole numbers?",
                new String[]{"String", "int", "boolean"}, 2, 20));
        exam.addQuestion(new TrueFalseQuestion("Java supports multiple inheritance of classes.", false, 10));
        exam.addQuestion(new TextQuestion("Which keyword is used to inherit a class in Java?", "extends", 40));

        Candidate aliya = new Candidate(1, "Aliya");
        Candidate daniyar = new Candidate(2, "Daniyar");
        Candidate timur = new Candidate(3, "Timur");
        exam.addCandidate(timur);
        exam.addCandidate(aliya);
        exam.addCandidate(daniyar);

        // Candidates take the exam
        exam.checkAnswers(aliya, new String[]{"new", "2", "true", "extends"});
        exam.checkAnswers(daniyar, new String[]{"New", "2", "false", "extends"});
        exam.checkAnswers(timur, new String[]{"class", "1", "false", "extends"});

        System.out.println(exam);
        printList("All questions", exam.getQuestions());

        // Polymorphism: one Person array, but each object has its own role
        System.out.println("\n--- People ---");
        Person[] people = {examiner, aliya, daniyar, timur};
        for (Person person : people) {
            System.out.println(person);
        }

        // Filtering
        printList("Filter: only text questions", exam.filterQuestionsByType("Text"));
        printList("Filter: candidates with 60 points or more", exam.filterCandidatesByMinScore(60));

        // Searching
        printList("Search: questions with the word \"keyword\"", exam.searchQuestions("keyword"));
        System.out.println("\n--- Search: candidates by id ---");
        System.out.println("id 2: " + exam.findCandidateById(2));
        System.out.println("id 99: " + exam.findCandidateById(99));

        // Sorting
        printList("Sort: questions by points", exam.sortQuestionsByPoints());
        printList("Sort: candidates by score", exam.sortCandidatesByScore());
        printList("Sort: candidates by name", exam.sortCandidatesByName());

        // equals() and hashCode()
        System.out.println("\n--- equals() and hashCode() ---");
        Candidate sameAliya = new Candidate(1, "Aliya");
        System.out.println("Same object (==): " + (aliya == sameAliya));
        System.out.println("equals(): " + aliya.equals(sameAliya));
        System.out.println("Same hashCode: " + (aliya.hashCode() == sameAliya.hashCode()));
        System.out.println("Aliya equals Daniyar: " + aliya.equals(daniyar));
        System.out.println("Second Aliya added to the exam: " + exam.addCandidate(sameAliya));
    }

    private static void printList(String title, List<?> list) {
        System.out.println("\n--- " + title + " ---");
        for (Object item : list) {
            System.out.println(item);
        }
    }
}
