public class Validator {
    // Checks whether a Bangladeshi mobile number has 11 digits and starts with 01.
    public static boolean isValidMobileNumber(String mobileNumber) {
        return mobileNumber != null && mobileNumber.matches("01\\d{9}");
    }

    // Checks whether the amount is greater than zero.
    public static boolean isValidAmount(double amount) {
        return amount > 0;
    }

    // Checks whether a PIN contains exactly 4 digits.
    public static boolean isValidPin(String pin) {
        return pin != null && pin.matches("\\d{4}");
    }
}
