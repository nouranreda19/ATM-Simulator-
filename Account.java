import java.util.ArrayList;

public class Account {
    private String userName;
    private int accountNumber;
    private int password;
    private double balance;
    private ArrayList<String> transactions;

    public Account(String userName, int accountNumber, int password, double balance) {
        this.userName = userName;
        this.accountNumber = accountNumber;
        this.password = password;
        this.balance = balance;
        this.transactions = new ArrayList<>();
        transactions.add("Account created with balance: " + balance);
    }

    public String getUserName() {return userName;}
    public int getAccountNumber() { return accountNumber; }
    public int getPassword() { return password; }
    public double getBalance() { return balance; }
    public ArrayList<String> getTransactions() { return transactions; }

    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Amount must be positive!");
            return false;
        }

        if (amount > balance) {
            System.out.println("Insufficient balance!");
            return false;
        }

        balance -= amount;
        transactions.add("Withdraw: -" + amount);
        return true;
    }

    public boolean deposit(double amount) {
        if (amount <= 0) {
            System.out.println("Amount must be positive!");
            return false;
        }

        balance += amount;
        transactions.add("Deposit: +" + amount);
        return true;
    }

    public void changePassword(int newPassword) {
        password = newPassword;
        transactions.add("Password changed");
    }
}
