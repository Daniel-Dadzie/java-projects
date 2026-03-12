import java.time.LocalTime;
import java.util.Scanner;

public class AlarmClock {
    public static void main(String[] args) throws InterruptedException {

        Scanner scanner = new Scanner(System.in);
        System.out.print("Set alarm hour (0-23): ");
        int hour = scanner.nextInt();
        System.out.print("Set alarm minute (0-59): ");
        int minute = scanner.nextInt();

        System.out.println("Alarm set for " + String.format("%02d:%02d", hour, minute));

        while(true) {
            LocalTime now = LocalTime.now();
            if(now.getHour() == hour && now.getMinute() == minute) {
                System.out.println("ALARM! Wake up!");
                break;
            }
            Thread.sleep(1000); // check every second
        }

        scanner.close();
    }
}