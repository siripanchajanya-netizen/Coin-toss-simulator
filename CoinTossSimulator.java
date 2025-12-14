import java.util.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class CoinTossSimulator {

    // Interface demonstrating abstraction
    interface Info {
        void show();
    }

    // Interface implementation
    static class InfoImpl implements Info {
        public void show() {
            System.out.println("Status: Running simulation...");
        }
    }

    // Recursive function to reverse a string
    static String rev(String s) {
        return (s.length() <= 1) ? s : rev(s.substring(1)) + s.charAt(0);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<String> history = new ArrayList<>();
        String[] faces = {"heads", "tails"};

        int total = 0, wins = 0, losses = 0;
        String again = "yes";

        Info info = new InfoImpl();

        System.out.println("======= COIN TOSS SIMULATOR =======");

        // Main game loop
        while (again.equalsIgnoreCase("yes")) {

            info.show();

            String choice = "";

            // Input validation
            while (true) {
                System.out.print("Choose Heads or Tails: ");
                choice = sc.nextLine().trim().toLowerCase();

                if (choice.equals("heads") || choice.equals("tails")) {
                    break;
                }
                System.out.println("Error: Choice must be 'heads' or 'tails'");
            }

            // Random coin toss
            String outcome = faces[(int) (Math.random() * 2)];
            System.out.println("Result: " + outcome);

            // Check win or loss
            if (outcome.equals(choice)) {
                System.out.println("You guessed: RIGHT!");
                wins++;
            } else {
                System.out.println("You guessed: WRONG!");
                losses++;
            }

            total++;

            // Store history with time
            String time = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("HH:mm:ss"));
            history.add(time + " — " + choice + " → " + outcome);

            // Reverse user choice
            System.out.println("Reverse of your choice: " + rev(choice));

            System.out.print("Again? (yes/no): ");
            again = sc.nextLine().trim();
        }

        // Summary
        System.out.println("\n========== SUMMARY ==========");
        System.out.println("Total tosses: " + total);
        System.out.println("Wins: " + wins);
        System.out.println("Losses: " + losses);

        if (total > 0) {
            System.out.printf("Win Rate: %.2f%%\n", (wins * 100.0 / total));
        }

        // View history
        System.out.print("\nView toss history? (yes/no): ");
        String viewHistory = sc.nextLine().trim();

        if (viewHistory.equalsIgnoreCase("yes")) {
            System.out.println("\n========= HISTORY =========");

            if (history.isEmpty()) {
                System.out.println("No history available.");
            } else {
                for (String record : history) {
                    System.out.println(record);
                }
            }
        }

        System.out.println("\nThank you for playing!");
        sc.close();
    }
}
