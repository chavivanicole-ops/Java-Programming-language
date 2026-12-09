package banking;

public class Main {

    public static void main(String[] args) {

        // Create first bank account object
        BankAccount account1 = new BankAccount("001", "John", 5000);

        // Create second bank account object
        BankAccount account2 = new BankAccount("002", "Mary", 10000);

        // Display account details
        System.out.println("FIRST BANK ACCOUNT");
        account1.displayAccount();

        System.out.println();

        System.out.println("SECOND BANK ACCOUNT");
        account2.displayAccount();

        // Test deposit
        System.out.println("\nDEPOSIT TRANSACTION");
        account1.deposit(2000);

        // Test withdrawal
        System.out.println("\nWITHDRAWAL TRANSACTION");
        account2.withdraw(3000);

        // Display updated balances
        System.out.println("\nUPDATED ACCOUNT BALANCES");
        account1.displayAccount();
        account2.displayAccount();

        // Test setter
        System.out.println("\nUPDATING ACCOUNT HOLDER");
        account1.setAccountHolder("John Kamau");

        System.out.println("Updated Name: " + account1.getAccountHolder());

        // Test validation
        System.out.println("\nTESTING VALIDATION");
        account1.deposit(-500);
        account2.withdraw(20000);
        account1.setBalance(-1000);

    }
}