package com.bms.bankingsystemmono.service;

import com.bms.bankingsystemmono.model.Account;
import com.bms.bankingsystemmono.model.Branch;
import com.bms.bankingsystemmono.model.Customer;
import com.bms.bankingsystemmono.repo.AccountRepository;
import com.bms.bankingsystemmono.repo.BranchRepository;
import com.bms.bankingsystemmono.repo.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
//import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@Service
public class AccountService {

    @Autowired
    CustomerRepository  customerRepository;

    @Autowired
    AccountRepository accountRepository;

    @Autowired
    BranchRepository branchRepository;

    private BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(12);

    public void createAccount(Integer customerId, Integer bankId, Long accountNum, String accountType, Double accBalance, String accStatus, String password) {
        Customer customer = customerRepository.findById(customerId).orElse(null);
        Branch branch = branchRepository.findById(bankId).orElse(null);
        System.out.println(customer.getFirstName()+" "+ branch.getBranchName());
        if(customer!=null && branch !=null){
            Account account = new Account();
            account.setCustomer(customer);
            account.setBranch(branch);
            account.setAccountNum(accountNum);
            account.setAccountType(accountType);
            account.setAccBalance(accBalance);
            account.setAccStatus(accStatus);
            account.setOpeningDate(new Date());
            account.setPassword(encoder.encode(password));
            System.out.println(account.getPassword());
            accountRepository.save(account);
        }
        else{
            System.out.println("Customer or branch not Valid, Please verify!");
        }
    }

    public ResponseEntity<List<Account>> getAllAccounts() {
        return new ResponseEntity<>(accountRepository.findAll(), HttpStatus.OK);
    }

    public ResponseEntity<Account> getAccount(Integer accountId) {
        Account account = accountRepository.findById(accountId).orElse(null);
        if(account != null){
            return new ResponseEntity<>(account, HttpStatus.OK);
        }
        return new ResponseEntity("Account not found", HttpStatus.INTERNAL_SERVER_ERROR);
    }

    public ResponseEntity<String> closeAccount(Integer accountId) {
        Account account = accountRepository.findById(accountId).orElse(null);
        if(account !=null){
            account.setAccStatus("Closed");
            return ResponseEntity.ok("Account closed successfully");
        }
        return new ResponseEntity("Account not found", HttpStatus.INTERNAL_SERVER_ERROR);
    }

    public ResponseEntity<List<Account>> getAccountByCustomer(Integer customerId) {
        Customer customer = customerRepository.findById(customerId).orElse(null);
        if(customer != null){
            return new ResponseEntity<>(accountRepository.findByCustomer(customer), HttpStatus.OK);
        }
        return new ResponseEntity("Customer not found", HttpStatus.INTERNAL_SERVER_ERROR);
    }

    public ResponseEntity<List<Account>> getAccountByBank(Integer branchId) {
        Branch branch = branchRepository.findById(branchId).orElse(null);
        if(branch != null){
            return new ResponseEntity<>(accountRepository.findByBranch(branch), HttpStatus.OK);
        }
        return new ResponseEntity("Branch not found", HttpStatus.INTERNAL_SERVER_ERROR);
    }

    public ResponseEntity<Double> getBalance(Long accountNum, String password) {
        Account account = accountRepository.findByAccountNum(accountNum);
        if(account != null){
            return new ResponseEntity<>(account.getAccBalance(), HttpStatus.OK);
//            if(passwordEncoder.matches(password, account.getPassword()))
//                return new ResponseEntity<>(account.getAccBalance(), HttpStatus.OK);
//            else
//                return new ResponseEntity("Invalid password, Retry again!", HttpStatus.INTERNAL_SERVER_ERROR);
        }
        return new ResponseEntity("Account not found", HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
