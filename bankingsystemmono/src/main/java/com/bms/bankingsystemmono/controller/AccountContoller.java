package com.bms.bankingsystemmono.controller;

import com.bms.bankingsystemmono.model.Account;
import com.bms.bankingsystemmono.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/api/account")
public class AccountContoller {

    @Autowired
    AccountService accountService;

    @PostMapping("/create/{branchId}/{customerId}")
    public void createAccount(@PathVariable Integer branchId, @PathVariable Integer customerId, @RequestBody Account accountData) {
        accountService.createAccount(branchId, customerId, accountData.getAccountNum(),accountData.getAccountType(), accountData.getAccBalance(), accountData.getAccStatus(), accountData.getPassword());
    }

    @GetMapping("/")
    public ResponseEntity<List<Account>> getAllAccounts() {
        return accountService.getAllAccounts();
    }

    @GetMapping("/get/{accountId}")
    public ResponseEntity<Account> getAccount(@PathVariable Integer accountId) {
        return accountService.getAccount(accountId);
    }

    @PutMapping("/close/{accountId}")
    public ResponseEntity<String> closeAccount(@PathVariable Integer accountId) {
        return accountService.closeAccount(accountId);
    }

    @GetMapping("/accountByCustomer/{customerId}")
    public ResponseEntity<List<Account>> getAccountByCustomer(@PathVariable Integer customerId){
        return accountService.getAccountByCustomer(customerId);
    }

    @GetMapping("/accountByBranch/{branchId}")
    public ResponseEntity<List<Account>> getAccountByBranch(@PathVariable Integer branchId){
        return accountService.getAccountByBank(branchId);
    }

    @GetMapping("/getBalance/{accountNum}")
    public ResponseEntity<Double> getBalance(@PathVariable Long accountNum, @RequestBody String password){
        return accountService.getBalance(accountNum, password);
    }
}