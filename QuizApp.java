package QuizApplication;
import java.util.Scanner;
public class QuizApp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int score = 0;
        char answer;

        System.out.println("Java Quiz");

        System.out.println("1. Which language is used for Android?");
        System.out.println("A. HTML");
        System.out.println("B. Java");
        System.out.println("C. CSS");
        System.out.print("Answer: ");
        answer = sc.next().toUpperCase().charAt(0);

        if (answer == 'B') {
            score++;
        }

        System.out.println("2. Which keyword creates an object?");
        System.out.println("A. class");
        System.out.println("B. public");
        System.out.println("C. new");
        System.out.print("Answer: ");
        answer = sc.next().toUpperCase().charAt(0);

        if (answer == 'C') {
            score++;
        }

        System.out.println("3. Which method starts a Java program?");
        System.out.println("A. main()");
        System.out.println("B. start()");
        System.out.println("C. run()");
        System.out.print("Answer: ");
        answer = sc.next().toUpperCase().charAt(0);

        if (answer == 'A') {
            score++;
        }

        System.out.println("4. Which data type stores whole numbers?");
        System.out.println("A. float");
        System.out.println("B. int");
        System.out.println("C. char");
        System.out.print("Answer: ");
        answer = sc.next().toUpperCase().charAt(0);

        if (answer == 'B') {
            score++;
        }

        System.out.println("5. Which symbol is used for equality?");
        System.out.println("A. =");
        System.out.println("B. +");
        System.out.println("C. ==");
        System.out.print("Answer: ");
        answer = sc.next().toUpperCase().charAt(0);

        if (answer == 'C') {
            score++;
        }

        System.out.println("Your Score: " + score + "/5");

        sc.close();
    }
}
