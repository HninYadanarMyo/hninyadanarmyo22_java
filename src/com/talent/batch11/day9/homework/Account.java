package com.talent.batch11.day9.homework;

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
        this.email = email;
        this.password = password;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.balance = balance;
        this.transactions = new ArrayList<>();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public List<Transaction> getTransactions() {
        return transactions;
    }

    public void setTransactions(List<Transaction> transactions) {
        this.transactions = transactions;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void deposit(double amount, int transactionId) {
        double previous = balance;
        balance += amount;
        transactions.add(new Transaction(transactionId, "Deposit", amount, previous));
    }

    public boolean withdraw(double amount, int transactionId) {
        if (amount > balance) {
            return false;
        }
        double previous = balance;
        balance -= amount;
        transactions.add(new Transaction(transactionId, "Withdraw", amount, previous));
        return true;
    }

    public boolean topUp(double amount, int transactionId) {
        if (amount > balance) {
            return false;
        }
        double previous = balance;
        balance -= amount;
        transactions.add(new Transaction(transactionId, "TopUp", amount, previous));
        return true;
    }

    public boolean transfer(Account receiver, double amount, int transactionId) {
        if (amount > balance) {
            return false;
        }

        double previousSender = balance;
        balance -= amount;
        transactions.add(new Transaction(transactionId, "Transfer Sent", amount, previousSender));

        double previousReceiver = receiver.balance;
        receiver.balance += amount;
        receiver.transactions.add(new Transaction(transactionId, "Transfer Received", amount, previousReceiver));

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

        for (Transaction transaction : transactions) {
            System.out.println(transaction);
        }
    }


}
