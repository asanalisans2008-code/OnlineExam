# Online Examination System

Assignment 2, Object-Oriented Programming. Student: Assanali Sansyzbay, group ST-2601.

## Classes

- `Person` (abstract): parent of `Candidate` and `Examiner`
- `Question` (abstract): parent of `TextQuestion`, `ChoiceQuestion` and `TrueFalseQuestion`
- `Exam`: the data pool; stores questions and candidates
- `Main`: shows how everything works

## Requirements

| Requirement | Where |
|---|---|
| Data abstraction | abstract classes `Person` and `Question` with abstract methods |
| Encapsulation | private fields, checks in constructors and setters, `Exam` returns copies of its lists |
| Inheritance | `Candidate extends Person`, `TextQuestion extends Question`, etc. |
| Polymorphism | `isCorrect()`, `getType()` and `getRole()` work differently in each child class |
| Filtering | `filterQuestionsByType()`, `filterCandidatesByMinScore()` |
| Searching | `searchQuestions()`, `findCandidateById()` |
| Sorting | `sortQuestionsByPoints()`, `sortCandidatesByScore()`, `sortCandidatesByName()` |
| `toString()`, `equals()`, `hashCode()` | `Person`, `Question`, `Exam` |

## How to run

Open the project in IntelliJ IDEA and run `Main`, or:

```
javac -d out src/*.java
java -cp out Main
```

## Output

```
Exam: Java Basics, questions: 4, candidates: 3, max score: 100

--- All questions ---
[Text] Which keyword creates an object in Java? (30 points)
[Choice] Which type stores whole numbers? (20 points) 1) String 2) int 3) boolean
[True/False] Java supports multiple inheritance of classes. (10 points)
[Text] Which keyword is used to inherit a class in Java? (40 points)

--- People ---
Examiner #1 Marat, subject: Programming
Candidate #1 Aliya, score: 90
Candidate #2 Daniyar, score: 100
Candidate #3 Timur, score: 50

--- Filter: only text questions ---
[Text] Which keyword creates an object in Java? (30 points)
[Text] Which keyword is used to inherit a class in Java? (40 points)

--- Filter: candidates with 60 points or more ---
Candidate #1 Aliya, score: 90
Candidate #2 Daniyar, score: 100

--- Search: questions with the word "keyword" ---
[Text] Which keyword creates an object in Java? (30 points)
[Text] Which keyword is used to inherit a class in Java? (40 points)

--- Search: candidates by id ---
id 2: Candidate #2 Daniyar, score: 100
id 99: null

--- Sort: questions by points ---
[True/False] Java supports multiple inheritance of classes. (10 points)
[Choice] Which type stores whole numbers? (20 points) 1) String 2) int 3) boolean
[Text] Which keyword creates an object in Java? (30 points)
[Text] Which keyword is used to inherit a class in Java? (40 points)

--- Sort: candidates by score ---
Candidate #2 Daniyar, score: 100
Candidate #1 Aliya, score: 90
Candidate #3 Timur, score: 50

--- Sort: candidates by name ---
Candidate #1 Aliya, score: 90
Candidate #2 Daniyar, score: 100
Candidate #3 Timur, score: 50

--- equals() and hashCode() ---
Same object (==): false
equals(): true
Same hashCode: true
Aliya equals Daniyar: false
Second Aliya added to the exam: false
```
