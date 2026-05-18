package com.talent.batch11.day9.homework;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Account {

    private int id;
    private String name;
    private String email;
    private String password;
    private String address;
    private String phoneNumber;
    private double balance;
    private List<Transaction> transactions;

    public Account(int id, String name, String email, String password,
                   String address, String phoneNumber, double balance) {

        this.id = id;
        this.name = name;
        setEmail(email);
        setPassword(password);
        this.address = address;
        setPhoneNumber(phoneNumber);
        this.balance = balance;
        this.transactions = new ArrayList<>();
    }
    public int getId() { return id; }
    public double getBalance() { return balance; }
    public List<Transaction> getTransactions() { return transactions; }

    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public String getPhoneNumber() { return phoneNumber; }
    public String getAddress() { return address; }

    public void setEmail(String email) {
        if (email.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            this.email = email;
        } else {
            throw new IllegalArgumentException("Invalid email format");
        }
    }

    public void setPassword(String password) {
        if (password.matches("^(?=.*[!@#$%^&*()_+=-]).{8,}$")) {
            this.password = password;
        } else {
            throw new IllegalArgumentException("Invalid password format");
        }
    }

    public void setPhoneNumber(String phoneNumber) {
        if (phoneNumber.matches("^09\\d{7,9}$")) {
            this.phoneNumber = phoneNumber;
        } else {
            throw new IllegalArgumentException("Invalid phone number");
        }
    }
    public void deposit(double amount, int transactionId) {
        if (amount <= 0) return;

        double prev = balance;
        balance += amount;

        transactions.add(new Transaction(transactionId, TransactionType.DEPOSIT, amount, prev));
    }

    public boolean withdraw(double amount, int transactionId) {
        if (amount <= 0 || amount > balance) return false;

        double prev = balance;
        balance -= amount;

        transactions.add(new Transaction(transactionId, TransactionType.WITHDRAW, amount, prev));
        return true;
    }

    public boolean topUp(double amount, int transactionId) {
        if (amount <= 0 || amount > balance) return false;

        double prev = balance;
        balance -= amount;

        transactions.add(new Transaction(transactionId, TransactionType.TOPUP, amount, prev));
        return true;
    }

    public boolean transfer(Account receiver, double amount, int transactionId) {
        if (receiver == null || amount <= 0 || amount > balance) return false;

        double senderPrev = balance;
        balance -= amount;

        transactions.add(new Transaction(transactionId, TransactionType.TRANSFER_SENT, amount, senderPrev));

        double receiverPrev = receiver.balance;
        receiver.balance += amount;

        receiver.transactions.add(
                new Transaction(transactionId, TransactionType.TRANSFER_RECEIVED, amount, receiverPrev)
        );

        return true;
    }


    public void showInfo() {
        System.out.println("\n===== Account Information =====");
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phoneNumber);
        System.out.println("Address: " + address);
        System.out.println("Balance: " + balance);
    }

    public void showTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }
        for (Transaction t : transactions) {
            System.out.println(t);
        }
    }

    public void printToFile(String filePath) {
        try (FileWriter writer = new FileWriter(filePath)) {

            writer.write("===== Account Information =====\n");
            writer.write("ID: " + id + "\n");
            writer.write("Name: " + name + "\n");
            writer.write("Email: " + email + "\n");
            writer.write("Phone: " + phoneNumber + "\n");
            writer.write("Address: " + address + "\n");
            writer.write("Balance: " + balance + "\n");

            writer.write("\n===== Transactions =====\n");

            if (transactions.isEmpty()) {
                writer.write("No transactions.\n");
            } else {
                for (Transaction t : transactions) {
                    writer.write(t.toString() + "\n");
                }
            }

            System.out.println("File exported successfully.");

        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}