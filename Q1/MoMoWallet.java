public class MoMoWallet {
    //constant

    public static final double DAILY_LIMIT = 5000.0;
    // Private attributes

    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;


    // Constructor
    public MoMoWallet(String ownerName, String phoneNumber, String pin) {
        if (phoneNumber == null || !phoneNumber.matches("0[0-9]{9}")) {
            throw new IllegalArgumentException(
                    "Invalid phone number. Phone number must start with '0' and must be 10 digits");

        }

        if (pin == null || !pin.matches("[0-9]{4}")) {
            throw new IllegalArgumentException("Invalid pin. pin must be a four digit number.");
        }

        this.ownerName = ownerName;
        this.phoneNumber = phoneNumber;
        this.pin = pin;
        this.balance = 0.0;
        this.withdrawnToday = 0.0;
        this.transactionCount = 0;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            return false;
        }
        balance += amount;
        transactionCount++;
        return true;

    }
    
    public boolean withdraw(double amount, String pin) {
        if (pin == null || !pin.equals(this.pin)) {
            return false;

        }
        if (amount <= 0) {
            return false;
        }

        if (amount > balance) {
            return false;
        }

        if (withdrawnToday + amount > DAILY_LIMIT) {
            return false;
        }

        balance -= amount;
        withdrawnToday += amount;
        transactionCount++;
        return true;
    }

    public boolean transfer(MoMoWallet receipient, double amount, String pin) {
        if (receipient == null) {
            return false;
        }

        if (receipient == this) {
            return false;
        }

        if (!withdraw(amount, pin)) {
            return false;
        }

        receipient.deposit(amount);
        return true;
    }

    public boolean changePin(String oldPin, String newpin) {
        if (oldPin == null || !oldPin.equals(this.pin)) {
            return false;
    }

        if (newpin == null || !newpin.matches("[0-9]{4}")) {
            return false;
        }

        this.pin = newpin;
        return true;
    }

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
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(7);
    }

    public static void main(String[] args) {
        MoMoWallet wallet = new MoMoWallet("Stephanie Esinam", "0245679018", "2254");
        System.out.println("Owner Name: " + wallet.getOwnerName());
        System.out.println("Phone Number: " + wallet.getMaskedPhone());
        System.out.println("Balance: " + wallet.getBalance());
        System.out.println("Transaction Count: " + wallet.getTransactionCount());
        System.out.println("Masked Phone Number: " + wallet.getMaskedPhone());
    }

    @Override
    public String toString() {
        return ownerName + " (" + getMaskedPhone() + "): GHS " + balance + String.format("%.2f", balance);
    }
}
