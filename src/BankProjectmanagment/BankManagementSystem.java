package BankProjectmanagment;

import java.util.*;

public class BankManagementSystem {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Account> accounts = new ArrayList<>();

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n--- Bank Menu ---");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Display All");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1 -> createAccount();
                case 2 -> deposit();
                case 3 -> withdraw();
                case 4 -> displayAll();
                case 5 -> System.out.println("Exit");
                default -> System.out.println("Invalid choice!");
            }

        } while (choice != 5);
    }

    static void createAccount() {
        System.out.print("Enter Acc No: ");
        int accNo = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Balance: ");
        double balance = sc.nextDouble();

        accounts.add(new Account(accNo, name, balance));
        System.out.println("Account Created!");
    }

    static Account findAccount(int accNo) {
        for (Account acc : accounts) {
            if (acc.accNo == accNo)
                return acc;
        }
        return null;
    }

    static void deposit() {
        System.out.print("Enter Acc No: ");
        int accNo = sc.nextInt();

        Account acc = findAccount(accNo);

        if (acc != null) {
            System.out.print("Enter Amount: ");
            double amt = sc.nextDouble();
            acc.deposit(amt);
        } else {
            System.out.println("Account Not Found");
        }
    }

    static void withdraw() {
        System.out.print("Enter Acc No: ");
        int accNo = sc.nextInt();

        Account acc = findAccount(accNo);

        if (acc != null) {
            System.out.print("Enter Amount: ");
            double amt = sc.nextDouble();

            try {
                acc.withdraw(amt);
            } catch (InsufficientBalanceException e) {
                System.out.println(e.getMessage());
            }

        } else {
            System.out.println("Account Not Found");
        }
    }

    static void displayAll() {
        for (Account acc : accounts) {
            acc.display();
        }
    }
}