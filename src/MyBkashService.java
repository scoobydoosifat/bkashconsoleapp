import java.util.List;
import java.util.Scanner;

public class MyBkashService {
    private Scanner scanner;
    private FileManager fileManager;
    private PinService pinService;

    public MyBkashService(Scanner scanner, FileManager fileManager, PinService pinService) {
        this.scanner = scanner;
        this.fileManager = fileManager;
        this.pinService = pinService;
    }

    // Shows My bKash submenu until the user chooses Back.
    public void showMyBkashMenu() {
        boolean running = true;

        while (running) {
            System.out.println();
            System.out.println("My bKash");
            System.out.println("1. Check Balance");
            System.out.println("2. Mini Statement");
            System.out.println("3. Profile Info");
            System.out.println("4. Back");
            System.out.print("Enter choice: ");

            String choice = scanner.nextLine().trim();

            if ("1".equals(choice)) {
                checkBalance();
            } else if ("2".equals(choice)) {
                showMiniStatement();
            } else if ("3".equals(choice)) {
                showProfileInfo();
            } else if ("4".equals(choice)) {
                running = false;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    // Shows latest saved balance after PIN verification.
    private void checkBalance() {
        if (!pinService.verifyPin()) {
            return;
        }

        User user = fileManager.loadUser();
        System.out.println("Current Balance: Tk " + String.format("%.2f", user.getBalance()));
    }

    // Shows recent transaction history after PIN verification.
    private void showMiniStatement() {
        if (!pinService.verifyPin()) {
            return;
        }

        List<String> transactions = fileManager.loadTransactions();

        if (transactions.isEmpty()) {
            System.out.println("No transaction history found.");
            return;
        }

        System.out.println("Mini Statement:");

        int startIndex = Math.max(0, transactions.size() - 5);
        for (int i = startIndex; i < transactions.size(); i++) {
            System.out.println(transactions.get(i));
        }
    }

    // Shows user profile information after PIN verification.
    private void showProfileInfo() {
        if (!pinService.verifyPin()) {
            return;
        }

        User user = fileManager.loadUser();
        System.out.println("Name: " + user.getName());
        System.out.println("Mobile Number: " + user.getMobileNumber());
    }
}
