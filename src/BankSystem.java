import java.util.HashMap;
import java.util.Map;

public class BankSystem {

    // accountNumber -> Account object mapping (HashMap)
    private Map<String, Account> accounts = new HashMap<>();

    public boolean createAccount(String name, String accountNumber, double initialBalance) {
        // Kalinma me accountNumber eka thiyenawada kiyala balanawa
        if (accounts.containsKey(accountNumber)) {
            System.out.println("Account number already exists: " + accountNumber);
            return false;
        }

        Account newAccount = new Account(name, accountNumber, initialBalance);
        accounts.put(accountNumber, newAccount);
        System.out.println("Account created successfully for " + name + " (" + accountNumber + ")");
        return true;
    }

    public Account getAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }

    public void depositToAccount(String accountNumber, double amount) {
        Account acc = accounts.get(accountNumber);
        if (acc == null) {
            System.out.println("Account not found: " + accountNumber);
            return;
        }
        acc.deposit(amount);
    }

    public void withdrawFromAccount(String accountNumber, double amount) {
        Account acc = accounts.get(accountNumber);
        if (acc == null) {
            System.out.println("Account not found: " + accountNumber);
            return;
        }
        acc.withdraw(amount);
    }

    public boolean transfer(String fromAccNo, String toAccNo, double amount) {
        // Ekama account ekata transfer karanna haduwoth nawaththanawa
        if (fromAccNo.equals(toAccNo)) {
            System.out.println("Cannot transfer to the same account");
            return false;
        }

        Account fromAcc = accounts.get(fromAccNo);
        Account toAcc = accounts.get(toAccNo);

        // Accounts dekama thiyenawada kiyala check karanawa
        if (fromAcc == null || toAcc == null) {
            System.out.println("Source or destination account not found");
            return false;
        }

        // Amount eka <= 0 nam transfer karanna ba
        if (amount <= 0) {
            System.out.println("Invalid transfer amount");
            return false;
        }

        // Mulinnma withdraw eka hari giyoth witharak deposit karanawa (nathi salli mawenne na)
        if (fromAcc.withdraw(amount)) {
            toAcc.deposit(amount);
            System.out.println("Transferred " + amount + " from " + fromAccNo + " to " + toAccNo);
            return true;
        } else {
            System.out.println("Transfer failed");
            return false;
        }
    }

    public void showAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts available");
            return;
        }

        System.out.println("--- All Accounts ---");
        for (Account acc : accounts.values()) {
            System.out.println("Acc No: " + acc.getAccountNumber()
                    + " | Name: " + acc.getName()
                    + " | Balance: " + acc.getBalance());
        }
    }
}