import java.util.Scanner;

public class CompoundInterestCalculator {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter principal amount: ");
        double principal = scanner.nextDouble();

        System.out.print("Enter annual interest rate (in %): ");
        double rate = scanner.nextDouble() / 100;

        System.out.print("Enter number of times compounded per year: ");
        int n = scanner.nextInt();

        System.out.print("Enter number of years: ");
        int time = scanner.nextInt();

        double amount = principal * Math.pow((1 + rate / n), n * time);

        System.out.println("Final amount after " + time + " years: $" + amount);

        scanner.close();
    }
}