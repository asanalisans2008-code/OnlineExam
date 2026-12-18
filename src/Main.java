public class Main {
    public static void main(String[] args) {
        // Create questions
        Question q1 = new Question("What is the capital of Kazakhstan?", "Astana", 30);
        Question q2 = new Question("How much is 7 * 8?", "56", 30);
        Question q3 = new Question("Which keyword creates an object in Java?", "new", 40);

        // Create an exam and add the questions
        Exam exam = new Exam("General Knowledge");
        exam.addQuestion(q1);
        exam.addQuestion(q2);
        exam.addQuestion(q3);

        // Create candidates
        Candidate c1 = new Candidate(1, "Aliya");
        Candidate c2 = new Candidate(2, "Daniyar");

        // Candidates take the exam
        exam.checkAnswers(c1, new String[]{"Astana", "56", "class"});
        exam.checkAnswers(c2, new String[]{"astana", "54", "new"});

        // Print objects
        System.out.println(exam);
        System.out.println(q1);
        System.out.println(q2);
        System.out.println(q3);
        System.out.println();
        System.out.println(c1);
        System.out.println(c2);
        System.out.println();

        // Compare candidates
        if (c1.isBetterThan(c2)) {
            System.out.println(c1.getName() + " has a higher score than " + c2.getName());
        } else if (c2.isBetterThan(c1)) {
            System.out.println(c2.getName() + " has a higher score than " + c1.getName());
        } else {
            System.out.println(c1.getName() + " and " + c2.getName() + " have equal scores");
        }

        // Compare questions
        if (q1.getPoints() == q2.getPoints()) {
            System.out.println("Questions 1 and 2 are worth the same points");
        } else {
            System.out.println("Questions 1 and 2 are worth different points");
        }
    }
}
