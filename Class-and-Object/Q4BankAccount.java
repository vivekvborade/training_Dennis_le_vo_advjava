/*
 * Create a BankAccount class with deposit and withdraw that rejects negative amounts.
 */
import java.util.Scanner;

class BankAccount {
    private double balance;

    BankAccount(double initialBalance) {
        balance = initialBalance >= 0 ? initialBalance : 0;
    }

    void deposit(double amount) {
        if (amount < 0) {
            System.out.println("Deposit rejected: amount cannot be negative.");
        } else {
            balance += amount;
            System.out.println("Deposit successful.");
        }
    }

    void withdraw(double amount) {
        if (amount < 0) {
            System.out.println("Withdrawal rejected: amount cannot be negative.");
        } else if (amount > balance) {
            System.out.println("Withdrawal rejected: insufficient funds.");
        } else {
            balance -= amount;
            System.out.println("Withdrawal successful.");
        }
    }

    double getBalance() {
        return balance;
    }
}

public class Q4BankAccount {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter initial balance: ");
        BankAccount account = new BankAccount(scanner.nextDouble());
        System.out.print("Enter deposit amount: ");
        account.deposit(scanner.nextDouble());
        System.out.print("Enter withdrawal amount: ");
        account.withdraw(scanner.nextDouble());

        System.out.println("Balance: " + account.getBalance());
        scanner.close();
    }
}
