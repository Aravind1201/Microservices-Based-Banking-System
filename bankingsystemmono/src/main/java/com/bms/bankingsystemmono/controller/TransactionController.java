package com.bms.bankingsystemmono.controller;

import com.bms.bankingsystemmono.model.Transaction;
import com.bms.bankingsystemmono.model.TransactionDto;
import com.bms.bankingsystemmono.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/api/transaction")
public class TransactionController {

    @Autowired
    TransactionService transactionService;

    @PostMapping("/deposit")
    public ResponseEntity<String> depositMoney(@RequestBody TransactionDto transactionDto) {
        return transactionService.depositMoney(transactionDto.getAccNum(), transactionDto.getAmount(), transactionDto.getPassword());
    }
    @PostMapping("/withdraw")
    public ResponseEntity<String> withdrawMoney(@RequestBody TransactionDto transactionDto) {
        return transactionService.withdrawMoney(transactionDto.getAccNum(), transactionDto.getAmount(), transactionDto.getPassword());
    }
    @PostMapping("/transfer")
    public ResponseEntity<String> transferMoney(@RequestBody TransactionDto transactionDto) {
        return transactionService.transferMoney(transactionDto.getAccNum(), transactionDto.getToAccNum(), transactionDto.getAmount(),transactionDto.getPassword() );
    }

    @GetMapping("/transactionHistory")
    public ResponseEntity<List<Transaction>> getTransactionHistory(@RequestBody TransactionDto transactionDto) {
        return transactionService.getTransactionHistory(transactionDto.getAccNum(), transactionDto.getPassword());
    }

    @GetMapping("/transactionHistoryByDate")
    public ResponseEntity<List<Transaction>> getTransactionHistoryByDate(@RequestBody TransactionDto transactionDto) {
        return transactionService.getTransactionHistoryByDate(transactionDto.getAccNum(), transactionDto.getPassword(), transactionDto.getBeginDate(), transactionDto.getEndDate());
    }

    @GetMapping("/transactionHistoryByDays")
    public ResponseEntity<List<Transaction>> getTransactionHistoryByDays(@RequestBody TransactionDto transactionDto) {
        return transactionService.getTransactionHistoryByDays(transactionDto.getAccNum(), transactionDto.getPassword(), transactionDto.getNumOfDays());
    }
}
