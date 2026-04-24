package com.bank.bankingsystem.model;

import java.util.ArrayList;

public class Account {
    private long accountNumber;
    private String holderName;
    private double balance;

    private ArrayList<Transaction> transactions = new ArrayList<>();

    public ArrayList<Transaction> getTransactions() {
    return transactions;
    }

    public Account(long accountNumber, String holderName) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = 0.0;
    }

   public void deposit(double amount) {
    if (amount <= 0) {
        System.out.println("Invalid deposit amount");
        return;
    }
    balance += amount;
    transactions.add(new Transaction("DEPOSITED", amount));
    System.out.println("Deposited successfully");
}

   public void withdraw(double amount) {
    if (amount <= 0) {
        System.out.println("Invalid withdrawal amount");
        return;
    }

    if (amount > balance) {
        System.out.println("Insufficient balance");
        return;
    }

    balance -= amount;
    transactions.add(new Transaction("WITHDRAWN", amount));
    System.out.println("Withdrawal successful");
}

public void printTransactions() {
    if (transactions.isEmpty()) {
        System.out.println("No transactions found");
        return;
    }

    for (Transaction t : transactions) {
        System.out.println(t);
    }
}

    public long getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }
}