import java.util.Scanner;

public class TransactionService {
    private Scanner scanner;
    private FileManager fileManager;
    private PinService pinService;

    public TransactionService(Scanner scanner, FileManager fileManager, PinService pinService) {
        this.scanner = scanner;
        this.fileManager = fileManager;
        this.pinService = pinService;
    }

    // Handles send money transaction.
    public void sendMoney() {
        System.out.print("Enter receiver mobile number: ");
        String receiverNumber = scanner.nextLine().trim();

        if (!Validator.isValidMobileNumber(receiverNumber)) {
            System.out.println("Invalid mobile number.");
            return;
        }

        double amount = readAmount("Enter send money amount: ");
        if (!Validator.isValidAmount(amount)) {
            System.out.println("Amount must be greater than zero.");
            return;
        }

        User user = fileManager.loadUser();
        if (amount > user.getBalance()) {
            System.out.println("Insufficient balance.");
            return;
        }

        if (!pinService.verifyPin()) {
            return;
        }

        user = fileManager.loadUser();
        user.setBalance(user.getBalance() - amount);
        fileManager.saveUser(user);
        fileManager.saveTransaction("Send Money | To: " + receiverNumber + " | Amount: " + formatMoney(amount)
                + " | Balance: " + formatMoney(user.getBalance()));

        System.out.println("Send Money successful.");
        System.out.println("Receiver: " + receiverNumber);
        System.out.println("Amount: Tk " + formatMoney(amount));
        System.out.println("Current Balance: Tk " + formatMoney(user.getBalance()));
    }

    // Handles mobile recharge transaction.
    public void mobileRecharge() {
        System.out.print("Enter mobile number: ");
        String mobileNumber = scanner.nextLine().trim();

        if (!Validator.isValidMobileNumber(mobileNumber)) {
            System.out.println("Invalid mobile number.");
            return;
        }

        String operatorName = selectOperator();
        if (operatorName == null) {
            System.out.println("Invalid operator choice.");
            return;
        }

        double amount = readAmount("Enter recharge amount: ");
        if (!Validator.isValidAmount(amount)) {
            System.out.println("Amount must be greater than zero.");
            return;
        }

        User user = fileManager.loadUser();
        if (amount > user.getBalance()) {
            System.out.println("Insufficient balance.");
            return;
        }

        if (!pinService.verifyPin()) {
            return;
        }

        user = fileManager.loadUser();
        user.setBalance(user.getBalance() - amount);
        fileManager.saveUser(user);
        fileManager.saveTransaction("Mobile Recharge | Number: " + mobileNumber + " | Operator: " + operatorName
                + " | Amount: " + formatMoney(amount) + " | Balance: " + formatMoney(user.getBalance()));

        System.out.println("Mobile recharge successful.");
        System.out.println("Number: " + mobileNumber);
        System.out.println("Operator: " + operatorName);
        System.out.println("Amount: Tk " + formatMoney(amount));
        System.out.println("Current Balance: Tk " + formatMoney(user.getBalance()));
    }

    // Handles merchant payment transaction.
    public void payment() {
        System.out.print("Enter merchant number: ");
        String merchantNumber = scanner.nextLine().trim();

        if (!Validator.isValidMobileNumber(merchantNumber)) {
            System.out.println("Invalid merchant number.");
            return;
        }

        double amount = readAmount("Enter payment amount: ");
        if (!Validator.isValidAmount(amount)) {
            System.out.println("Amount must be greater than zero.");
            return;
        }

        User user = fileManager.loadUser();
        if (amount > user.getBalance()) {
            System.out.println("Insufficient balance.");
            return;
        }

        System.out.print("Enter reference: ");
        String reference = scanner.nextLine().trim();

        if (!pinService.verifyPin()) {
            return;
        }

        user = fileManager.loadUser();
        user.setBalance(user.getBalance() - amount);
        fileManager.saveUser(user);
        fileManager.saveTransaction("Payment | Merchant: " + merchantNumber + " | Amount: " + formatMoney(amount)
                + " | Reference: " + reference + " | Balance: " + formatMoney(user.getBalance()));

        System.out.println("Payment successful.");
        System.out.println("Merchant: " + merchantNumber);
        System.out.println("Reference: " + reference);
        System.out.println("Amount: Tk " + formatMoney(amount));
        System.out.println("Current Balance: Tk " + formatMoney(user.getBalance()));
    }

    // Handles cash out transaction with a 1.85 percent charge.
    public void cashOut() {
        final double cashOutChargeRate = 0.0185;

        System.out.print("Enter agent number: ");
        String agentNumber = scanner.nextLine().trim();

        if (!Validator.isValidMobileNumber(agentNumber)) {
            System.out.println("Invalid agent number.");
            return;
        }

        double amount = readAmount("Enter cash out amount: ");
        if (!Validator.isValidAmount(amount)) {
            System.out.println("Amount must be greater than zero.");
            return;
        }

        double charge = amount * cashOutChargeRate;
        double totalDeduction = amount + charge;

        System.out.println("Cash Out Amount: Tk " + formatMoney(amount));
        System.out.println("Charge: Tk " + formatMoney(charge));
        System.out.println("Total Deduction: Tk " + formatMoney(totalDeduction));

        User user = fileManager.loadUser();
        if (totalDeduction > user.getBalance()) {
            System.out.println("Insufficient balance including charge.");
            return;
        }

        if (!pinService.verifyPin()) {
            return;
        }

        user = fileManager.loadUser();
        user.setBalance(user.getBalance() - totalDeduction);
        fileManager.saveUser(user);
        fileManager.saveTransaction("Cash Out | Agent: " + agentNumber + " | Amount: " + formatMoney(amount)
                + " | Charge: " + formatMoney(charge) + " | Balance: " + formatMoney(user.getBalance()));

        System.out.println("Cash out successful.");
        System.out.println("Agent: " + agentNumber);
        System.out.println("Cash Out Amount: Tk " + formatMoney(amount));
        System.out.println("Charge: Tk " + formatMoney(charge));
        System.out.println("Current Balance: Tk " + formatMoney(user.getBalance()));
    }

    private String selectOperator() {
        System.out.println("Select Operator:");
        System.out.println("1. Grameenphone");
        System.out.println("2. Robi");
        System.out.println("3. Banglalink");
        System.out.println("4. Airtel");
        System.out.println("5. Teletalk");
        System.out.print("Enter choice: ");

        String choice = scanner.nextLine().trim();

        if ("1".equals(choice)) {
            return "Grameenphone";
        } else if ("2".equals(choice)) {
            return "Robi";
        } else if ("3".equals(choice)) {
            return "Banglalink";
        } else if ("4".equals(choice)) {
            return "Airtel";
        } else if ("5".equals(choice)) {
            return "Teletalk";
        }

        return null;
    }

    private double readAmount(String message) {
        System.out.print(message);
        String input = scanner.nextLine().trim();

        try {
            return Double.parseDouble(input);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private String formatMoney(double amount) {
        return String.format("%.2f", amount);
    }
}
