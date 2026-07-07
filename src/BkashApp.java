import java.util.Scanner;

public class BkashApp {
    private Scanner scanner;
    private FileManager fileManager;
    private PinService pinService;
    private TransactionService transactionService;
    private MyBkashService myBkashService;

    public BkashApp(Scanner scanner, FileManager fileManager) {
        this.scanner = scanner;
        this.fileManager = fileManager;
        this.pinService = new PinService(scanner, fileManager);
        this.transactionService = new TransactionService(scanner, fileManager, pinService);
        this.myBkashService = new MyBkashService(scanner, fileManager, pinService);
    }

    // Starts the main menu and keeps the app running until Exit is selected.
    public void start() {
        boolean running = true;

        while (running) {
            showMainMenu();
            String choice = scanner.nextLine().trim();

            if ("1".equals(choice)) {
                transactionService.sendMoney();
            } else if ("2".equals(choice)) {
                transactionService.mobileRecharge();
            } else if ("3".equals(choice)) {
                transactionService.payment();
            } else if ("4".equals(choice)) {
                transactionService.cashOut();
            } else if ("5".equals(choice)) {
                myBkashService.showMyBkashMenu();
            } else if ("6".equals(choice)) {
                pinService.resetPin();
            } else if ("7".equals(choice)) {
                running = false;
                System.out.println("Thank you for using bKash.");
            } else {
                System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    private void showMainMenu() {
        System.out.println();
        System.out.println("bKash");
        System.out.println("1. Send Money");
        System.out.println("2. Mobile Recharge");
        System.out.println("3. Payment");
        System.out.println("4. Cash Out");
        System.out.println("5. My bKash");
        System.out.println("6. Reset PIN");
        System.out.println("7. Exit");
        System.out.print("Enter choice: ");
    }
}
