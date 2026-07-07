public class User {
    private String name;
    private String mobileNumber;
    private String pin;
    private double balance;

    public User(String name, String mobileNumber, String pin, double balance) {
        this.name = name;
        this.mobileNumber = mobileNumber;
        this.pin = pin;
        this.balance = balance;
    }

    public String getName() {
        return name;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public String getPin() {
        return pin;
    }

    public double getBalance() {
        return balance;
    }

    public void setPin(String pin) {
        this.pin = pin;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }
}
