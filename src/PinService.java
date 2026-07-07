import java.util.Scanner;

public class PinService {
    private Scanner scanner;
    private FileManager fileManager;

    public PinService(Scanner scanner, FileManager fileManager) {
        this.scanner = scanner;
        this.fileManager = fileManager;
    }

    // Asks for a PIN and compares it with the latest saved user PIN.
    public boolean verifyPin() {
        User user = fileManager.loadUser();

        System.out.print("Enter bKash PIN: ");
        String enteredPin = scanner.nextLine().trim();

        if (user.getPin().equals(enteredPin)) {
            return true;
        }

        System.out.println("Wrong PIN. Transaction cancelled.");
        return false;
    }

    // Changes the user's PIN after checking the current PIN.
    public void resetPin() {
        User user = fileManager.loadUser();

        System.out.print("Enter current PIN: ");
        String currentPin = scanner.nextLine().trim();

        if (!user.getPin().equals(currentPin)) {
            System.out.println("Wrong current PIN. PIN reset failed.");
            return;
        }

        System.out.print("Enter new 4-digit PIN: ");
        String newPin = scanner.nextLine().trim();

        if (!Validator.isValidPin(newPin)) {
            System.out.println("Invalid PIN. PIN must be exactly 4 digits.");
            return;
        }

        System.out.print("Confirm new PIN: ");
        String confirmPin = scanner.nextLine().trim();

        if (!newPin.equals(confirmPin)) {
            System.out.println("PINs did not match. PIN reset failed.");
            return;
        }

        user.setPin(newPin);
        fileManager.saveUser(user);
        System.out.println("PIN reset successful.");
    }
}
