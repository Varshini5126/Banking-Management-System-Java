package studentmanagement;
import java.util.ArrayList;
import java.util.Scanner;

interface BankingOperations {
    void deposit(double amount);
    void withdraw(double amount);
    void checkBalance();
    void showHistory();
}

abstract class BankAccount implements BankingOperations {

    private String accountNumber;
    private String holderName;
    private double balance;

    protected ArrayList<String> transactions =
            new ArrayList<>();

    public BankAccount(String accountNumber,
            String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    public double getBalance() {
        return balance;
    }

    protected void setBalance(double balance) {
        this.balance = balance;
    }

    public void displayDetails() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + holderName);
    }

    public abstract void accountType();

    public void checkBalance() {
        System.out.println("Available Balance: Rs. " + balance);
    }

    public void showHistory() {
        System.out.println("\nTransaction History:");

        if (transactions.isEmpty()) {
            System.out.println("No transactions available.");
        } else {
            for (String transaction : transactions) {
                System.out.println(transaction);
            }
        }
    }
}

class SavingsAccount extends BankAccount {

    public SavingsAccount(String number,
            String name, double balance) {
        super(number, name, balance);
    }

    @Override
    public void accountType() {
        System.out.println("Account Type: Savings Account");
    }

    @Override
    public void deposit(double amount) {

        if (amount > 0) {
            setBalance(getBalance() + amount);
            transactions.add("Deposited: Rs. " + amount);
            System.out.println("Deposit Successful!");
        } else {
            System.out.println("Invalid Amount!");
        }
    }

    @Override
    public void withdraw(double amount) {

        if (amount > 0 && amount <= getBalance()) {
            setBalance(getBalance() - amount);
            transactions.add("Withdrawn: Rs. " + amount);
            System.out.println("Withdrawal Successful!");
        } else {
            System.out.println("Invalid Amount or Insufficient Balance!");
        }
    }
}

public class BankingManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Account Holder Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Account Number: ");
        String number = sc.nextLine();

        BankAccount account =
                new SavingsAccount(number, name, 1000);

        int choice;

        do {
            System.out.println("\n===== BANKING MANAGEMENT SYSTEM =====");
            System.out.println("1. Account Details");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. Transaction History");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    account.displayDetails();
                    account.accountType();
                    break;

                case 2:
                    System.out.print("Enter deposit amount: ");
                    double deposit = sc.nextDouble();
                    account.deposit(deposit);
                    break;

                case 3:
                    System.out.print("Enter withdrawal amount: ");
                    double withdraw = sc.nextDouble();
                    account.withdraw(withdraw);
                    break;

                case 4:
                    account.checkBalance();
                    break;

                case 5:
                    account.showHistory();
                    break;

                case 6:
                    System.out.println("Thank you for banking with us!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 6);

        sc.close();
    }
}


