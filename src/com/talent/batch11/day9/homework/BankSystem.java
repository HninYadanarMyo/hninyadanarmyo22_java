package com.talent.batch11.day9.homework;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BankSystem {
    static Scanner sc = new Scanner(System.in);
    static List<Account> accounts = new ArrayList<>();

    static int accountIdCounter = 1;
    static int transactionIdCounter = 1;

    public static Account register() {
        System.out.println("\n===== Create Account =====");

        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("Enter email: ");
        String email = sc.nextLine();

        if (findByEmail(email) != null) {
            System.out.println("Email already exists.");
            return register();
        }
        System.out.print("Enter password: ");
        String password = sc.nextLine();

        System.out.print("Enter address: ");
        String address = sc.nextLine();

        System.out.print("Enter phone number: ");
        String phone = sc.nextLine();

        if (findByPhone(phone) != null) {
            System.out.println("Phone number already exists.");
            return register();
        }
        System.out.print("Enter initial balance: ");
        double balance = sc.nextDouble();
        sc.nextLine();

        Account account = new Account(
                accountIdCounter++,
                name,
                email,
                password,
                address,
                phone,
                balance
        );

        accounts.add(account);

        System.out.println("Account created successfully!");
        return account;
    }

    public static Account login() {
        System.out.println("\n===== Login =====");

        System.out.print("Enter email: ");
        String email = sc.nextLine();

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        Account account = findByEmail(email);

        if (account != null && account.getPassword().equals(password)) {
            System.out.println("Login successful!");
            return account;
        }

        System.out.println("Invalid email or password.");
        return null;
    }

    public static void userMenu(Account user) {
        while (true) {
            user.showInfo();

            System.out.println("\n===== User Menu =====");
            System.out.println("1. Deposit Money");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Transfer Money");
            System.out.println("4. Top Up");
            System.out.println("5. Check Balance");
            System.out.println("6. View Transactions");
            System.out.println("7. Logout");
            System.out.print("Choose option: ");

            int option = sc.nextInt();
            sc.nextLine();

            switch (option) {
                case 1:
                    System.out.print("Enter deposit amount: ");
                    double depositAmount = sc.nextDouble();
                    sc.nextLine();

                    if (depositAmount <= 0) {
                        System.out.println("Invalid amount.");
                        break;
                    }

                    user.deposit(depositAmount, transactionIdCounter++);
                    System.out.println("Deposit successful.");
                    break;

                case 2:
                    System.out.print("Enter withdraw amount: ");
                    double withdrawAmount = sc.nextDouble();
                    sc.nextLine();

                    if (withdrawAmount <= 0) {
                        System.out.println("Invalid amount.");
                        break;
                    }

                    if (user.withdraw(withdrawAmount, transactionIdCounter++)) {
                        System.out.println("Withdraw successful.");
                    } else {
                        System.out.println("Insufficient balance.");
                    }
                    break;

                case 3:
                    System.out.print("Enter receiver phone number: ");
                    String receiverPhone = sc.nextLine();

                    Account receiver = findByPhone(receiverPhone);

                    if (receiver == null) {
                        System.out.println("Receiver not found.");
                        break;
                    }

                    if (receiver == user) {
                        System.out.println("Cannot transfer to yourself.");
                        break;
                    }

                    System.out.print("Enter amount: ");
                    double transferAmount = sc.nextDouble();
                    sc.nextLine();

                    if (transferAmount <= 0) {
                        System.out.println("Invalid amount.");
                        break;
                    }

                    System.out.print("Enter password: ");
                    String confirmPassword = sc.nextLine();

                    if (!user.getPassword().equals(confirmPassword)) {
                        System.out.println("Incorrect password.");
                        break;
                    }

                    if (user.transfer(receiver, transferAmount, transactionIdCounter++)) {
                        System.out.println("Transfer successful.");
                    } else {
                        System.out.println("Insufficient balance.");
                    }

                    break;

                case 4:
                    System.out.print("Enter top up amount: ");
                    double topUpAmount = sc.nextDouble();
                    sc.nextLine();

                    if (topUpAmount <= 0) {
                        System.out.println("Invalid amount.");
                        break;
                    }

                    if (user.topUp(topUpAmount, transactionIdCounter++)) {
                        System.out.println("Top Up successful.");
                    } else {
                        System.out.println("Insufficient balance.");
                    }

                    break;

                case 5:
                    System.out.println("Current Balance: " + user.getBalance());
                    break;

                case 6:
                    user.showTransactions();
                    break;

                case 7:
                    System.out.println("Logged out.");
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }

    public static Account findByEmail(String email) {
        for (Account account : accounts) {
            if (account.getEmail().equals(email)) {
                return account;
            }
        }
        return null;
    }

    public static Account findByPhone(String phone) {
        for (Account account : accounts) {
            if (account.getPhoneNumber().equals(phone)) {
                return account;
            }
        }
        return null;
    }
    public static void main(String[] args) {

        while (true) {
            System.out.println("\n===== Welcome To Banking System =====");
            System.out.println("1. Login");
            System.out.println("2. Create Account");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    Account loginUser = login();
                    if (loginUser != null) {
                        userMenu(loginUser);
                    }
                    break;

                case 2:
                    Account newUser = register();
                    userMenu(newUser);
                    break;

                case 3:
                    System.out.println("Thank you!");
                    return;

                default:
                    System.out.println("Invalid option.");
            }
        }
    }

}
