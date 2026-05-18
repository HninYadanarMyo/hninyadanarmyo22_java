package com.talent.batch11.day9.homework;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class BankSystem {

    static Scanner sc = new Scanner(System.in);
    static List<Account> accounts = new ArrayList<>();
    static int accountIdCounter = 1;
    static int transactionIdCounter = 1;

    public static Account findByEmail(String email) {
        for (Account a : accounts) {
            if (a.getEmail().equals(email)) return a;
        }
        return null;
    }

    public static Account findByPhone(String phone) {
        for (Account a : accounts) {
            if (a.getPhoneNumber().equals(phone)) return a;
        }
        return null;
    }

    public static Account register() {
        while (true) {
            try {
                System.out.println("\n===== Create Account =====");

                System.out.print("Enter name: ");
                String name = sc.nextLine();

                System.out.print("Enter email: ");
                String email = sc.nextLine();
                if (findByEmail(email) != null) {
                    System.out.println("Email already exists.");
                    continue;
                }

                System.out.print("Enter password: ");
                String password = sc.nextLine();

                System.out.print("Enter address: ");
                String address = sc.nextLine();

                System.out.print("Enter phone: ");
                String phone = sc.nextLine();
                if (findByPhone(phone) != null) {
                    System.out.println("Phone already exists.");
                    continue;
                }

                System.out.print("Enter balance: ");
                double balance = sc.nextDouble();
                sc.nextLine();

                if (balance <= 0) {
                    System.out.println("Balance must be > 0");
                    continue;
                }

                Account acc = new Account(
                        accountIdCounter++,
                        name,
                        email,
                        password,
                        address,
                        phone,
                        balance
                );

                accounts.add(acc);
                System.out.println("Account created!");
                return acc;

            } catch (Exception e) {
                System.out.println("Invalid input. Try again.");
                sc.nextLine();
            }
        }
    }

    public static Account login() {

        System.out.println("\n===== Login =====");

        System.out.print("Email: ");
        String email = sc.nextLine();

        System.out.print("Password: ");
        String password = sc.nextLine();

        Account acc = findByEmail(email);

        if (acc != null && acc.getPassword().equals(password)) {
            System.out.println("Login success!");
            return acc;
        }

        System.out.println("Invalid credentials.");
        return null;
    }
    public static void userMenu(Account user) {
        while (true) {
            user.showInfo();

            System.out.println("\n1.Deposit");
            System.out.println("2.Withdraw");
            System.out.println("3.Transfer");
            System.out.println("4.TopUp");
            System.out.println("5.Current Balance");
            System.out.println("6.Transactions");
            System.out.println("7.PrintToFile");
            System.out.println("8.Logout");

            System.out.print("Choose: ");
            int op = sc.nextInt();
            sc.nextLine();

            switch (op) {

                case 1:
                    System.out.print("Amount: ");
                    double dAmt = sc.nextDouble();
                    sc.nextLine();

                    user.deposit(dAmt, transactionIdCounter++);
                    System.out.println("Deposit done");
                    break;

                case 2:
                    System.out.print("Amount: ");
                    double wAmt = sc.nextDouble();
                    sc.nextLine();

                    if (user.withdraw(wAmt, transactionIdCounter++)) {
                        System.out.println("Withdraw done");
                    } else {
                        System.out.println("Failed");
                    }
                    break;

                case 3:
                    System.out.print("Receiver phone: ");
                    String phone = sc.nextLine();

                    Account receiver = findByPhone(phone);

                    if (receiver == null) {
                        System.out.println("Receiver not found");
                        break;
                    }

                    System.out.print("Amount: ");
                    double tAmt = sc.nextDouble();
                    sc.nextLine();

                    if (user.transfer(receiver, tAmt, transactionIdCounter++)) {
                        System.out.println("Transfer done");
                    } else {
                        System.out.println("Failed");
                    }
                    break;

                case 4:
                    System.out.print("TopUp amount: ");
                    double topAmt = sc.nextDouble();
                    sc.nextLine();

                    if (user.topUp(topAmt, transactionIdCounter++)) {
                        System.out.println("TopUp done");
                    } else {
                        System.out.println("Failed");
                    }
                    break;

                case 5:
                    System.out.println("Balance: " + user.getBalance());
                    break;

                case 6:
                    user.showTransactions();
                    break;

                case 7:
                    System.out.print("File name: ");
                    String file = sc.nextLine();
                    user.printToFile(file);
                    break;

                case 8:
                    System.out.println("Logged out");
                    return;

                default:
                    System.out.println("Invalid option");
            }
        }
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1.Login 2.Register 3.Exit");
            int c = sc.nextInt();
            sc.nextLine();
            switch (c) {
                case 1:
                    Account u1 = login();
                    if (u1 != null) {
                        userMenu(u1);
                    }
                    break;

                case 2:
                    Account u2 = register();
                    userMenu(u2);
                    break;

                case 3:
                    return;

                default:
                    System.out.println("Invalid option");
            }
        }
    }
}