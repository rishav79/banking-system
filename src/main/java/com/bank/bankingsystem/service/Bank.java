package com.bank.bankingsystem.service;

import com.bank.bankingsystem.model.Account;
import org.springframework.stereotype.Service;

import java.util.HashMap;

@Service
public class Bank {

    private HashMap<Long, Account> accounts = new HashMap<>();

    // Create Account
    public String createAccount(long accNo, String name) {
        if (accounts.containsKey(accNo)) {
            return "Account already exists!";
        }

        accounts.put(accNo, new Account(accNo, name));
        return "Account created successfully";
    }

    // Deposit
    public String deposit(long accNo, double amount) {
        Account acc = accounts.get(accNo);

        if (acc == null) {
            return "Account not found";
        }

        acc.deposit(amount);
        return "Amount deposited successfully";
    }

    // Withdraw
    public String withdraw(long accNo, double amount) {
        Account acc = accounts.get(accNo);

        if (acc == null) {
            return "Account not found";
        }

        if (acc.getBalance() < amount) {
            return "Insufficient balance";
        }

        acc.withdraw(amount);
        return "Amount withdrawn successfully";
    }

    // Check Balance
    public double getBalance(long accNo) {
        Account acc = accounts.get(accNo);

        if (acc == null) {
            throw new RuntimeException("Account not found");
        }

        return acc.getBalance();
    }

    // Transfer
    public String transfer(long from, long to, double amount) {
        Account sender = accounts.get(from);
        Account receiver = accounts.get(to);

        if (sender == null || receiver == null) {
            return "Invalid account";
        }

        if (sender.getBalance() < amount) {
            return "Insufficient funds";
        }

        sender.withdraw(amount);
        receiver.deposit(amount);

        return "Transfer successful";
    }

    // Transactions
    public String getTransactions(long accNo) {
        Account acc = accounts.get(accNo);

        if (acc == null) {
            return "Account not found";
        }

        return acc.getTransactions().toString();
    }
}