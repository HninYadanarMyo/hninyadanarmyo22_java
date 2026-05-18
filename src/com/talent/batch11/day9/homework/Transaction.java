package com.talent.batch11.day9.homework;

import java.time.LocalDateTime;

public class Transaction {
    private int id;
    private LocalDateTime createdDate;
    private TransactionType transactionType;
    private double amount;
    private double previousAmount;

    public Transaction(int id, TransactionType transactionType, double amount, double previousAmount) {
        this.id = id;
        this.createdDate = LocalDateTime.now();
        this.transactionType = transactionType;
        this.amount = amount;
        this.previousAmount = previousAmount;
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(TransactionType transactionType) {
        this.transactionType = transactionType;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public double getPreviousAmount() {
        return previousAmount;
    }

    public void setPreviousAmount(double previousAmount) {
        this.previousAmount = previousAmount;
    }

    @Override
    public String toString() {
        return "\nTransaction ID: " + id +
                "\nDate: " + createdDate +
                "\nType: " + transactionType +
                "\nAmount: " + amount +
                "\nPrevious Balance: " + previousAmount +
                "\n-------------------------";
    }
}
