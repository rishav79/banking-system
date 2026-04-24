package com.bank.bankingsystem.controller;

import com.bank.bankingsystem.service.Bank;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/bank")
public class BankController {

    @Autowired
    private Bank bank;

    @PostMapping("/create/{accNo}/{name}")
    public String createAccount(@PathVariable long accNo, @PathVariable String name) {
        return bank.createAccount(accNo, name);
    }

    @PostMapping("/deposit/{accNo}/{amt}")
    public String deposit(@PathVariable long accNo, @PathVariable double amt) {
        return bank.deposit(accNo, amt);
    }

    @PostMapping("/withdraw/{accNo}/{amt}")
    public String withdraw(@PathVariable long accNo, @PathVariable double amt) {
        return bank.withdraw(accNo, amt);
    }

    @GetMapping("/balance/{accNo}")
    public double balance(@PathVariable long accNo) {
        return bank.getBalance(accNo);
    }

    @PostMapping("/transfer/{from}/{to}/{amt}")
    public String transfer(@PathVariable long from, @PathVariable long to, @PathVariable double amt) {
        return bank.transfer(from, to, amt);
    }

    @GetMapping("/transactions/{accNo}")
    public String transactions(@PathVariable long accNo) {
        return bank.getTransactions(accNo);
    }
}