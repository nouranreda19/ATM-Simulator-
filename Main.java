import java.util.Scanner;
import java.util.ArrayList;
public class Main {

    public static void main(String[] args) {

        System.out.println("---------------------------------------------------------------");
        System.out.println("                         ATM Simulator                         ");
        System.out.println("---------------------------------------------------------------");

        Scanner input = new Scanner(System.in);
        ArrayList<Account> accounts = new ArrayList<>();

        accounts.add(new Account("Nouran", 12345, 9998, 30000.0));
        accounts.add(new Account("Hana", 67890, 2389, 10000.0));
        accounts.add(new Account("Heba", 8973, 4780, 20000.0));

        while (true) {

            ATM.showMenu();
            String choice = input.nextLine();

            switch (choice) {

                case "1":
                    ATM.addAccount(accounts, input);
                    break;
                case "2":
                    ATM.withdraw(accounts, input);
                    break;
                case "3":
                    ATM.deposit(accounts, input);
                    break;
                case "4":
                    ATM.showBalance(accounts, input);
                    break;
                case "5":
                    ATM.changePassword(accounts, input);
                    break;
                case "6":
                    ATM.showTransactions(accounts, input);
                    break;

                case "7":
                    System.out.println("Thank you for using ATM Simulator!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}