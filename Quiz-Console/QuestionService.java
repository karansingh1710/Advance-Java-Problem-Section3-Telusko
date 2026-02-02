import java.util.Scanner;

public class QuestionService {
    Question[] questions = new Question[5];

    public QuestionService() {
        Question q1 = new Question(
                1,
                "What does OOP stand for?",
                "Object Oriented Programming",
                "Open Operating Program",
                "Object Operating Process",
                "Optional Output Program",
                "a");

        Question q2 = new Question(
                2,
                "Which data structure follows FIFO principle?",
                "Stack",
                "Tree",
                "Queue",
                "Graph",
                "c");

        Question q3 = new Question(
                3,
                "Which keyword is used to inherit a class in Java?",
                "inherit",
                "implements",
                "extends",
                "super",
                "c");

        Question q4 = new Question(
                4,
                "Which of the following is NOT a programming language?",
                "Python",
                "Java",
                "HTML",
                "C++",
                "c");

        Question q5 = new Question(
                5,
                "What is the default value of an int instance variable in Java?",
                "1",
                "null",
                "0",
                "undefined",
                "c");

                questions[0] = q1;
                questions[1] = q2;
                questions[2] = q3;
                questions[3] = q4;
                questions[4] = q5;
    }

    public void displayQuestions() {
        Scanner sc=new Scanner(System.in);
        int score=0;
        for (Question q : questions) {
            q.displayQuestion();
            System.out.print("Your answer: ");
            String userAns=sc.nextLine();
            if(userAns.equalsIgnoreCase(q.getAns())){
                score++;
            }
        }
        System.out.println("Your total score is: "+score+"/"+questions.length);
            System.out.println();
        }
        
}
