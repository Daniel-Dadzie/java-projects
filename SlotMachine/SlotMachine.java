import java.util.Random;

public class SlotMachine {
    public static void main(String[] args) {

        Random random = new Random();
        String[] symbols = {"🍒", "🍋", "🍉", "⭐", "7️⃣"};

        String s1 = symbols[random.nextInt(symbols.length)];
        String s2 = symbols[random.nextInt(symbols.length)];
        String s3 = symbols[random.nextInt(symbols.length)];

        System.out.println("Slot Machine Result:");
        System.out.println(s1 + " | " + s2 + " | " + s3);

        if(s1.equals(s2) && s2.equals(s3)) {
            System.out.println("Jackpot! You win!");
        } else {
            System.out.println("Better luck next time!");
        }
    }
}