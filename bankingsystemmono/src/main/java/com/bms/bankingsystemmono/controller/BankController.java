package com.bms.bankingsystemmono.controller;

import com.bms.bankingsystemmono.model.Bank;
import com.bms.bankingsystemmono.model.Branch;
import com.bms.bankingsystemmono.model.Customer;
import com.bms.bankingsystemmono.service.BankService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/api/bank")
public class BankController {

    @Autowired
    BankService bankService;

    @PostMapping("/create")
    public ResponseEntity<String> createBank(@RequestBody Bank bankData) {
        return bankService.createBank(bankData.getBankName(), bankData.getCustomerCare());
    }

    @GetMapping("/")
    public ResponseEntity<List<Bank>> getAllBanks() {
        return bankService.getAllBanks();
    }

    @GetMapping("/bankById/{bankId}")
    public ResponseEntity<Bank> getBankById(@PathVariable Integer bankId) {
        return bankService.getBankById(bankId);
    }

    @PutMapping("/updateBank/{bankId}")
    public ResponseEntity<String> updateBank(@PathVariable Integer bankId, @RequestBody Bank bankData) {
        return bankService.updateBank(bankId, bankData.getBankName(), bankData.getCustomerCare());
    }

    @DeleteMapping("/deleteBank/{bankId}")
    public ResponseEntity<String> deleteBank(@PathVariable Integer bankId) {
        return bankService.deleteBank(bankId);
    }

    @GetMapping("/branchList/{bankId}")
    public ResponseEntity<List<Branch>> getAllBankBranches(@PathVariable Integer bankId){
        return bankService.getAllBankBranches(bankId);
    }

    @GetMapping("/customerList/{bankId}")
    public ResponseEntity<List<Customer>> getAllBankCustomers(@PathVariable Integer bankId){
        return bankService.getAllBankCustomers(bankId);
    }
}
