public class WalletTest {
    public static void main(String[] args) {
        MomoWallet stephanie = new MomoWallet("Stephanie Esinam", "0245679018", "2254");
        MomoWallet kelvin = new MomoWallet("Kelvin Asare", "0243654198", "2657");

        System.out.println("Wallets");
        System.out.println(stephanie);
        System.out.println(kelvin);
        // Valid and Invalid withdrawals

        System.out.println("Valid Deposit: " + stephanie.deposit(55000));
        System.out.println("Invalid Deposit: " + stephanie.deposit(-10000));

        //Withdrawal with wrong Pin and Succesful withdrawal
        System.out.println("Withdraw wrong pin: " + stephanie.withdraw(200, "4367"));
        System.out.println("Successful withdrawal: " + stephanie.withdraw(2200, "2254"));

        // A transfer between wallets
        System.out.println("Transfer of 1500 from Stephanie to Kelvin: " + stephanie.transfer(kelvin, 1500, "2254"));

        // Withdrawal larger than balance
        System.out.println("Withdraw over balance: " + stephanie.withdraw(10000, "2254"));

        // A withdrawal that breaks the daily limit
        System.out.println("Stephanie withdraws 2000 in the morning " + stephanie.withdraw(6000, "2254"));

        // A PIN Change
        System.out.println("change PIN : " + stephanie.changePin("2254", "6678"));

        // Invalid Phone Number
        System.out.println("stephanie transactions: " + stephanie.getTransactionCount());

        try{
            new MomoWallet("Test", "3277786154", "1567");        
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        
        System.out.println(stephanie);
        System.out.println(kelvin);
        
 
    }
}
