import java.util.Random;

public class DiceRoller {
    public static void main(String[] args) {

        Random random = new Random();
        int dice1 = random.nextInt(6) + 1; // 1 to 6
        int dice2 = random.nextInt(6) + 1;

        System.out.println("You rolled:");
        System.out.println("Dice 1: " + dice1);
        System.out.println("Dice 2: " + dice2);
        System.out.println("Total: " + (dice1 + dice2));
    }
}