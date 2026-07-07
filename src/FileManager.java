import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class FileManager {
    private static final String USER_FILE = "user_data.txt";
    private static final String TRANSACTION_FILE = "transactions.txt";

    // Creates the required text files with default information if they do not exist.
    public void createDefaultFilesIfMissing() {
        File userFile = new File(USER_FILE);
        File transactionFile = new File(TRANSACTION_FILE);

        try {
            if (!userFile.exists()) {
                User defaultUser = new User("Sifat Ibne Mazib", "01700000000", "1212", 5000);
                saveUser(defaultUser);
            }

            if (!transactionFile.exists()) {
                transactionFile.createNewFile();
            }
        } catch (IOException e) {
            System.out.println("Could not create required data files.");
        }
    }

    // Reads user information from user_data.txt.
    public User loadUser() {
        String name = "";
        String mobileNumber = "";
        String pin = "";
        double balance = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(USER_FILE))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split("=", 2);

                if (parts.length == 2) {
                    String key = parts[0].trim();
                    String value = parts[1].trim();

                    if ("name".equalsIgnoreCase(key)) {
                        name = value;
                    } else if ("mobile".equalsIgnoreCase(key)) {
                        mobileNumber = value;
                    } else if ("pin".equalsIgnoreCase(key)) {
                        pin = value;
                    } else if ("balance".equalsIgnoreCase(key)) {
                        balance = Double.parseDouble(value);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Could not read user data.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid balance format in user_data.txt.");
        }

        return new User(name, mobileNumber, pin, balance);
    }

    // Writes the latest user information to user_data.txt.
    public void saveUser(User user) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(USER_FILE))) {
            writer.write("name=" + user.getName());
            writer.newLine();
            writer.write("mobile=" + user.getMobileNumber());
            writer.newLine();
            writer.write("pin=" + user.getPin());
            writer.newLine();
            writer.write("balance=" + String.format("%.2f", user.getBalance()));
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Could not save user data.");
        }
    }

    // Adds a new transaction line to transactions.txt.
    public void saveTransaction(String transactionDetails) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String dateTime = LocalDateTime.now().format(formatter);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(TRANSACTION_FILE, true))) {
            writer.write(dateTime + " | " + transactionDetails);
            writer.newLine();
        } catch (IOException e) {
            System.out.println("Could not save transaction history.");
        }
    }

    // Loads all transaction history lines from transactions.txt.
    public List<String> loadTransactions() {
        List<String> transactions = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(TRANSACTION_FILE))) {
            String line;

            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    transactions.add(line);
                }
            }
        } catch (IOException e) {
            System.out.println("Could not read transaction history.");
        }

        return transactions;
    }
}
