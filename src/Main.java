import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        FileManager fileManager = new FileManager();

        fileManager.createDefaultFilesIfMissing();

        System.out.println("Welcome to bKash USSD Console");
        System.out.print("Dial USSD Code: ");
        String ussdCode = scanner.nextLine().trim();

        if ("*247#".equals(ussdCode)) {
            BkashApp app = new BkashApp(scanner, fileManager);
            app.start();
        } else {
            System.out.println("Invalid USSD code. Please dial *247# to start.");
        }

        scanner.close();
    }
}
