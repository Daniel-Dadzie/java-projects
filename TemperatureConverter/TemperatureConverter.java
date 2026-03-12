import java.util.Scanner;

public class TemperatureConverter {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("1. Celsius to Fahrenheit");
        System.out.println("2. Fahrenheit to Celsius");
        System.out.print("Choose option: ");
        int choice = scanner.nextInt();

        if (choice == 1) {
            System.out.print("Enter temperature in Celsius: ");
            double c = scanner.nextDouble();
            double f = (c * 9/5) + 32;
            System.out.println("Temperature in Fahrenheit: " + f);
        }
        else if (choice == 2) {
            System.out.print("Enter temperature in Fahrenheit: ");
            double f = scanner.nextDouble();
            double c = (f - 32) * 5/9;
            System.out.println("Temperature in Celsius: " + c);
        }
        else {
            System.out.println("Invalid choice.");
        }

        scanner.close();
    }
}