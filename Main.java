import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        try (Scanner scanner = new Scanner(System.in)) {
            Tracker tracker = new Tracker();

            while (true) {

                System.out.println("\n=== Coding Tracker ===");
                System.out.println("1. Log coding session");
                System.out.println("2. View total hours");
                System.out.println("3. View streak");
                System.out.println("4. Exit");

                int choice = scanner.nextInt();

                if (choice == 1) {

                    System.out.print("Enter date (YYYY-MM-DD): ");
                    String date = scanner.next();

                    System.out.print("Enter hours coded: ");
                    int hours = scanner.nextInt();

                    tracker.addSession(date, hours);

                }

                else if (choice == 2) {

                    System.out.println("Total hours coded: " + tracker.getTotalHours());

                }

                else if (choice == 3) {

                    System.out.println("Current streak: " + tracker.getStreak() + " days");

                }

                else if (choice == 4) {

                    System.out.println("Goodbye!");
                    break;

                }

            }
        }

    }

}
