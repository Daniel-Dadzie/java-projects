import java.util.Scanner;

public class WeightConverter {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("1. Convert KG to Pounds");
        System.out.println("2. Convert Pounds to KG");
        System.out.print("Choose option: ");
        int choice = scanner.nextInt();

        if (choice == 1) {
            System.out.print("Enter weight in KG: ");
            double kg = scanner.nextDouble();
            double pounds = kg * 2.20462;
            System.out.println("Weight in pounds: " + pounds);
        }
        else if (choice == 2) {
            System.out.print("Enter weight in pounds: ");
            double pounds = scanner.nextDouble();
            double kg = pounds / 2.20462;
            System.out.println("Weight in KG: " + kg);
        }
        else {
            System.out.println("Invalid choice.");
        }

        scanner.close();
    }
}