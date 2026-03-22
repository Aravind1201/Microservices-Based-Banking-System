package com.bms.bankingsystemmono.service;

import com.bms.bankingsystemmono.model.Account;
import com.bms.bankingsystemmono.model.Transaction;
import com.bms.bankingsystemmono.repo.AccountRepository;
import com.bms.bankingsystemmono.repo.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
//import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class TransactionService {

    @Autowired
    TransactionRepository  transactionRepository;

    @Autowired
    AccountRepository accountRepository;

//    @Autowired
//    PasswordEncoder  passwordEncoder;

    public ResponseEntity<String> createTransaction(Transaction transaction) {
        transactionRepository.save(transaction);
        return ResponseEntity.ok("Transaction created successfully");
    }

    public ResponseEntity<String> depositMoney(Long accNum, Double amount, String password) {
        Account  account = accountRepository.findByAccountNum(accNum);
        Transaction transaction = new Transaction();
        if(account != null) {
            transaction.setAccount(account);
            transaction.setTransactionAmount(amount);
            transaction.setTransactionDate(new Date());
            transaction.setTransactionType("Deposit");
//            if(passwordEncoder.matches(password, account.getPassword())) {
                Double currentBalance = account.getAccBalance();
                account.setAccBalance(currentBalance + amount);
                accountRepository.save(account);
                transaction.setTransactionStatus("Success");
                createTransaction(transaction);
                return ResponseEntity.ok("Money deposited successfully");
//            }
//            transaction.setTransactionStatus("Failed");
//            transaction.setFailedReason("Invalid password");
//            createTransaction(transaction);
//            return new ResponseEntity("Invalid password, Retry again!", HttpStatus.INTERNAL_SERVER_ERROR);
        }
        transaction.setTransactionStatus("Failed");
        transaction.setFailedReason("Account Not Found");
        createTransaction(transaction);
        return new ResponseEntity("Account not found", HttpStatus.INTERNAL_SERVER_ERROR);
    }

    public ResponseEntity<String> withdrawMoney(Long accNum, Double amount, String password) {
        Account account = accountRepository.findByAccountNum(accNum);
        if(account != null) {
//            if(passwordEncoder.matches(password, account.getPassword())) {
                Double currentBalance = account.getAccBalance();
                account.setAccBalance(currentBalance - amount);
                accountRepository.save(account);
                return ResponseEntity.ok("Money withdrawn successfully");
//            }
//            return new ResponseEntity("Invalid password, Retry again!", HttpStatus.INTERNAL_SERVER_ERROR);
        }
        return new ResponseEntity("Account not found", HttpStatus.INTERNAL_SERVER_ERROR);
    }

    public ResponseEntity<String> transferMoney(Long accNum, Long toAccNum, Double amount, String password) {
        Account account = accountRepository.findByAccountNum(accNum);
        if(account != null) {
            Account toAccount = accountRepository.findByAccountNum(toAccNum);
            if(toAccount != null){
//                if(passwordEncoder.matches(password, account.getPassword())) {
                    account.setAccBalance(account.getAccBalance() - amount);
                    toAccount.setAccBalance(toAccount.getAccBalance() + amount);
                    accountRepository.save(account);
                    accountRepository.save(toAccount);
                    return ResponseEntity.ok("Money transferred successfully");
//                }
//                return new ResponseEntity("Invalid password, Retry again!", HttpStatus.INTERNAL_SERVER_ERROR);
            }
            return new ResponseEntity("To Account not found", HttpStatus.INTERNAL_SERVER_ERROR);
        }
        return new ResponseEntity("Account not found", HttpStatus.INTERNAL_SERVER_ERROR);
    }

    public ResponseEntity<List<Transaction>> getTransactionHistory(Long accNum, String password) {
        Account account = accountRepository.findByAccountNum(accNum);
        if(account != null) {
//            if(passwordEncoder.matches(password, account.getPassword())) {
                return new ResponseEntity<>(transactionRepository.findByAccount(account), HttpStatus.OK);
//            }
//            return new ResponseEntity("Invalid password, Retry again!", HttpStatus.INTERNAL_SERVER_ERROR);
        }
        return new ResponseEntity("Account not found", HttpStatus.INTERNAL_SERVER_ERROR);
    }

    public ResponseEntity<List<Transaction>> getTransactionHistoryByDate(Long accNum, String password, Date beginDate, Date endDate) {
        Account account = accountRepository.findByAccountNum(accNum);
        if(account != null) {
//            if(passwordEncoder.matches(password, account.getPassword())) {
                return new ResponseEntity<>(transactionRepository.findByAccountAndTransactionDateBetween(account, beginDate, endDate), HttpStatus.OK);
//            }
//            return new ResponseEntity("Invalid password, Retry again!", HttpStatus.INTERNAL_SERVER_ERROR);
        }
        return new ResponseEntity("Account not found", HttpStatus.INTERNAL_SERVER_ERROR);
    }

    public ResponseEntity<List<Transaction>> getTransactionHistoryByDays(Long accNum, String password, Integer numOfDays) {
        return null;
    }
}
