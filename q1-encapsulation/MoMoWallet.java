// my name: Georgeo Khama
// student id: 22441947
// question 1 - encapsulation

public class MoMoWallet {

    public static final double DAILY_LIMIT = 5000.0;

    private String ownerName;
    private final String phoneNumber;   // final because phone number never changes
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;

    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        // first check the phone number
        if (phoneNumber.length() != 10) {
            throw new IllegalArgumentException("phone must be 10 digits");
        }
        if (phoneNumber.charAt(0) != '0') {
            throw new IllegalArgumentException("phone must start with 0");
        }
        // loop through and make sure every char is a digit
        for (int i = 0; i < phoneNumber.length(); i++) {
            if (!Character.isDigit(phoneNumber.charAt(i))) {
                throw new IllegalArgumentException("phone must be all digits");
            }
        }
        // now check the pin
        if (pin.length() != 4) {
            throw new IllegalArgumentException("pin must be 4 digits");
        }
        for (int i = 0; i < pin.length(); i++) {
            if (!Character.isDigit(pin.charAt(i))) {
                throw new IllegalArgumentException("pin must be all digits");
            }
        }

        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0;          // new wallet starts empty
        this.withdrawnToday = 0;
        this.transactionCount = 0;
    }

    // helper to check if a string is all digits (I wrote this myself)
    private boolean allDigits(String s) {
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) < '0' || s.charAt(i) > '9') {
                return false;
            }
        }
        return true;
    }

    public boolean deposit(double amount) {
        // can't deposit 0 or negative money
        if (amount <= 0) {
            System.out.println("  [debug] deposit rejected, amount = " + amount);
            return false;
        }
        balance = balance + amount;
        transactionCount = transactionCount + 1;
        return true;
    }

    public boolean withdraw(double amount, String pin) {
        // check pin first
        if (pin.equals(this.pin) == false) {
            System.out.println("  [debug] wrong pin");
            return false;
        }
        // amount must be positive
        if (amount <= 0) {
            return false;
        }
        // must have enough money
        if (amount > balance) {
            System.out.println("  [debug] not enough balance");
            return false;
        }
        // daily limit check
        if (withdrawnToday + amount > DAILY_LIMIT) {
            System.out.println("  [debug] would go over daily limit");
            return false;
        }

        balance = balance - amount;
        withdrawnToday = withdrawnToday + amount;
        transactionCount = transactionCount + 1;
        return true;
    }

    public boolean transfer(MoMoWallet to, double amount, String pin) {
        // null check
        if (to == null) {
            return false;
        }
        // can't transfer to yourself
        if (to == this) {
            return false;
        }
        // use my own withdraw so all the rules still apply
        boolean ok = this.withdraw(amount, pin);
        if (ok == false) {
            return false;
        }
        // deposit into the other wallet
        boolean ok2 = to.deposit(amount);
        if (ok2 == false) {
            return false;
        }
        return true;
    }

    public boolean changePin(String oldPin, String newPin) {
        // old pin must be correct
        if (oldPin.equals(this.pin) == false) {
            return false;
        }
        // new pin must be 4 digits
        if (newPin.length() != 4) {
            return false;
        }
        if (allDigits(newPin) == false) {
            return false;
        }
        this.pin = newPin;
        return true;
    }

    // getters only - no setters!
    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public double getBalance() {
        return balance;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    public String getMaskedPhone() {
        // 0241234567 -> 024****567
        String first = phoneNumber.substring(0, 3);
        String last = phoneNumber.substring(7, 10);
        return first + "****" + last;
    }

    @Override
    public String toString() {
        // show balance with 2 decimal places
        return ownerName + " (" + getMaskedPhone() + "): GHS " + String.format("%.2f", balance);
    }
}