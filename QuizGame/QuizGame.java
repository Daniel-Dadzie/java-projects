import java.util.Scanner;

public class QuizGame {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int score = 0;

        System.out.println("Welcome to the Quiz Game!");

        System.out.println("1) What is the capital of France?");
        System.out.println("a) Paris  b) London  c) Rome");
        String answer = scanner.nextLine();
        if(answer.equalsIgnoreCase("a")) score++;

        System.out.println("2) 5 + 7 = ?");
        System.out.println("a) 10  b) 12  c) 13");
        answer = scanner.nextLine();
        if(answer.equalsIgnoreCase("b")) score++;

        System.out.println("3) Java is a ___?");
        System.out.println("a) Animal  b) Programming Language  c) City");
        answer = scanner.nextLine();
        if(answer.equalsIgnoreCase("b")) score++;

        System.out.println("\nYour total score: " + score + "/3");

        scanner.close();
    }
}