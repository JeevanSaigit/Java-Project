package javaProject;

import java.util.*;

// simple custom exception
class InvalidResponseException extends Exception {
    public InvalidResponseException(String msg) {
        super(msg);
    }
}

// abstract class
abstract class Question {
    String text;
    String A, B, C, D;
    String correct;

    Question(String text, String A, String B, String C, String D, String correct) {
        this.text = text;
        this.A = A;
        this.B = B;
        this.C = C;
        this.D = D;
        this.correct = correct;
    }

    public abstract boolean check(String ans);
}

// inheritance: MCQ extends Question
class MCQ extends Question {
    MCQ(String text, String A, String B, String C, String D, String correct) {
        super(text, A, B, C, D, correct);
    }

    public boolean check(String ans) {
        return ans.equalsIgnoreCase(correct);
    }
}

// main quiz class
public class QuizApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // ---------------------------------------------------------
        // CREATE 15 QUESTIONS
        // ---------------------------------------------------------
        Question[] q = new Question[15];

        q[0] = new MCQ("Which is a Java datatype?", "A) number", "B) int", "C) digit", "D) value", "B");
        q[1] = new MCQ("Assignment operator?", "A) =", "B) ==", "C) ===", "D) =>", "A");
        q[2] = new MCQ("Loop that runs at least once?", "A) for", "B) while", "C) do-while", "D) none", "C");
        q[3] = new MCQ("Java input class?", "A) Scanner", "B) reader", "C) console", "D) input", "A");
        q[4] = new MCQ("Keyword for creating object?", "A) new", "B) make", "C) build", "D) obj", "A");
        q[5] = new MCQ("OOP concept?", "A) Looping", "B) Encapsulation", "C) Debugging", "D) Printing", "B");
        q[6] = new MCQ("Single-line comment?", "A) //", "B) /* */", "C) <!-- -->", "D) ##", "A");
        q[7] = new MCQ("Objects stored in?", "A) Stack", "B) Heap", "C) Register", "D) ROM", "B");
        q[8] = new MCQ("Keyword to define class?", "A) class", "B) struct", "C) method", "D) type", "A");
        q[9] = new MCQ("Not a Java keyword?", "A) public", "B) static", "C) integer", "D) private", "C");
        q[10] = new MCQ("Java file extension?", "A) .jav", "B) .java", "C) .jv", "D) .class", "B");
        q[11] = new MCQ("Stores characters?", "A) char", "B) int", "C) float", "D) byte", "A");
        q[12] = new MCQ("Logical OR operator?", "A) &&", "B) ||", "C) !", "D) &", "B");
        q[13] = new MCQ("NOT a loop?", "A) for", "B) while", "C) repeat", "D) do-while", "C");
        q[14] = new MCQ("Java is?", "A) High level", "B) Low level", "C) Machine code", "D) Binary", "A");

        // ---------------------------------------------------------
        // RANDOM ORDER GENERATION (very basic shuffle)
        // ---------------------------------------------------------
        int[] order = new int[15];
        for (int i = 0; i < 15; i++) order[i] = i;

        for (int i = 0; i < 15; i++) {
            int r = (int)(Math.random() * 15);
            int temp = order[i];
            order[i] = order[r];
            order[r] = temp;
        }

        // tracking wrong answers
        String[] wrong = new String[15];
        int wrongCount = 0;

        int score = 0;

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        // ---------------------------------------------------------
        // QUIZ LOOP — automatically moves to next question
        // ---------------------------------------------------------
        for (int i = 0; i < 15; i++) {

            int index = order[i];
            Question current = q[index];

            System.out.println("\nQ" + (i + 1) + ": " + current.text);
            System.out.println(current.A);
            System.out.println(current.B);
            System.out.println(current.C);
            System.out.println(current.D);

            String ans = "";

            while (true) {
                System.out.print("Enter A/B/C/D: ");
                ans = sc.nextLine().trim().toUpperCase();

                if (ans.equals("A") || ans.equals("B") || ans.equals("C") || ans.equals("D"))
                    break;

                System.out.println("Invalid input, try again.");
            }

            if (current.check(ans)) {
                score++;
                System.out.println("Correct!");
            } else {
                System.out.println("Wrong! Correct answer: " + current.correct);
                wrong[wrongCount] =
                        "Q" + (i + 1) +
                        " | Your Answer: " + ans +
                        " | Correct Answer: " + current.correct;
                wrongCount++;
            }
        }

        // ---------------------------------------------------------
        // FINAL RESULTS
        // ---------------------------------------------------------
        System.out.println("\n===========================");
        System.out.println("Student: " + name);
        System.out.println("Final Score: " + score + " / 15");
        System.out.println("===========================\n");

    }
        	
        }