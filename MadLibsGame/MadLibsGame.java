import java.util.Scanner;

public class MadLibsGame {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a name: ");
        String name = scanner.nextLine();

        System.out.print("Enter a place: ");
        String place = scanner.nextLine();

        System.out.print("Enter an adjective: ");
        String adjective = scanner.nextLine();

        System.out.print("Enter a noun: ");
        String noun = scanner.nextLine();

        System.out.print("Enter a verb: ");
        String verb = scanner.nextLine();

        System.out.println("\n--- Your Story ---");
        System.out.println("One day, " + name + " went to " + place + ".");
        System.out.println("It was a very " + adjective + " day.");
        System.out.println("Suddenly, a " + noun + " appeared!");
        System.out.println(name + " decided to " + verb + " quickly.");
        System.out.println("It was an unforgettable adventure!");

        scanner.close();
    }
}