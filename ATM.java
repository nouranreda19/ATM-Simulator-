import java.util.ArrayList;
import java.util.Scanner;

public class ATM {
    public static void showMenu() {
        System.out.println("\n********************* choose a process: *********************");
        System.out.println("1: Add an account");
        System.out.println("2: Withdraw");
        System.out.println("3: Deposit");
        System.out.println("4: Show balance");
        System.out.println("5: Change password");
        System.out.println("6: Show transaction history");
        System.out.println("7: Exit");
        System.out.println("*************************************************************");
        System.out.print("Enter the process number: ");
    }

    public static Account login(ArrayList<Account> accounts, Scanner input) {

        System.out.print("Enter account number: ");
        int accountNumber = input.nextInt();

        System.out.print("Enter account password: ");
        int password = input.nextInt();
        input.nextLine();

        for (Account acc : accounts) {
            if (acc.getAccountNumber() == accountNumber &&
                    acc.getPassword() == password) {
                System.out.println("Welcome " + acc.getUserName());
                return acc;
            }
        }

        System.out.println("Wrong account number or password!");
        return null;
    }

    public static void addAccount(ArrayList<Account> accounts, Scanner input) {

        System.out.print("Enter account name: ");
        String name = input.nextLine();

        System.out.print("Enter account number: ");
        int accountNumber = input.nextInt();
        input.nextLine();

        for (Account account : accounts) {
            if (account.getAccountNumber() == accountNumber) {
                System.out.println("This account already exists");
                return;
            }
        }

        System.out.print("Enter account password: ");
        int password = input.nextInt();

        System.out.print("Enter account balance: ");
        double balance = input.nextDouble();
        input.nextLine();

        accounts.add(new Account(name, accountNumber, password, balance));
        System.out.println("Account added successfully!");
    }

    public static void withdraw(ArrayList<Account> accounts, Scanner input) {

        Account user = login(accounts, input);
        if (user != null) {
            System.out.print("Enter amount you want to withdraw: ");
            double amount = input.nextDouble();
            input.nextLine();

            if (user.withdraw(amount)) {
                System.out.println("Withdraw successful!");
                System.out.println("New balance: " + user.getBalance());
            }
        }
    }

    public static void deposit(ArrayList<Account> accounts, Scanner input) {

        Account user = login(accounts, input);
        if (user != null) {
            System.out.print("Enter amount you want to deposit: ");
            double amount = input.nextDouble();
            input.nextLine();

            if (user.deposit(amount)) {
                System.out.println("Deposit successful!");
                System.out.println("New balance: " + user.getBalance());
            }
        }
    }

    public static void showBalance(ArrayList<Account> accounts, Scanner input) {

        Account user = login(accounts, input);
        if (user != null) {
            System.out.println("Your balance is: " + user.getBalance());
        }
    }

    public static void changePassword(ArrayList<Account> accounts, Scanner input) {

        Account user = login(accounts, input);
        if (user != null) {
            System.out.print("Enter new password: ");
            int newPassword = input.nextInt();
            input.nextLine();

            user.changePassword(newPassword);
            System.out.println("Password changed successfully!");
        }
    }

    public static void showTransactions(ArrayList<Account> accounts, Scanner input) {

        Account user = login(accounts, input);
        if (user != null) {
            System.out.println("Transaction History:");
            for (String s : user.getTransactions()) {
                System.out.println(s);
            }
            System.out.println("Current balance: " + user.getBalance());
        }
    }
}
