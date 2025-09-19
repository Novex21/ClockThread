import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

class Clock {
    // Shared time variable
    private volatile LocalDateTime currentTime;

    // Formatter for output
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("HH:mm:ss dd-MM-yyyy");

    public Clock() {
        currentTime = LocalDateTime.now();
    }

    // Method to update the current time continuously
    public void startUpdating() {
        Thread updater = new Thread(() -> {
            while (true) {
                currentTime = LocalDateTime.now();
                try {
                    Thread.sleep(500); // update every half second
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }, "Time-Updater");

        updater.setPriority(Thread.MIN_PRIORITY); // lower priority
        updater.start();
    }

    // Method to continuously display the current time
    public void startDisplaying() {
        Thread displayer = new Thread(() -> {
            while (true) {
                System.out.println("Current Time: " +
                        currentTime.format(FORMATTER));
                try {
                    Thread.sleep(1000); // print every second
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }, "Time-Displayer");

        displayer.setPriority(Thread.MAX_PRIORITY); // higher priority
        displayer.start();
    }
}

public class Main {
    public static void main(String[] args) {
        Clock clock = new Clock();
        clock.startUpdating();   // start updating thread
        clock.startDisplaying(); // start display thread
    }
}