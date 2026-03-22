package com.bms.bankingsystemmono.service;

import com.bms.bankingsystemmono.model.Bank;
import com.bms.bankingsystemmono.model.Branch;
import com.bms.bankingsystemmono.model.Customer;
import com.bms.bankingsystemmono.repo.BankRepository;
import com.bms.bankingsystemmono.repo.BranchRepository;
import com.bms.bankingsystemmono.repo.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BankService {

    @Autowired
    BankRepository bankRepository;

    @Autowired
    BranchRepository branchRepository;

    @Autowired
    CustomerRepository customerRepository;

    public ResponseEntity<String> createBank(String bName, String customerCare) {
        Bank bank = new Bank(bName, customerCare);
        bankRepository.save(bank);
        return ResponseEntity.ok("Bank created successfully");
    }

    public ResponseEntity<List<Bank>> getAllBanks() {
        return new ResponseEntity(bankRepository.findAll(), HttpStatus.FOUND);
    }

    public ResponseEntity<Bank> getBankById(Integer bankId) {
        Bank bank = bankRepository.findById(bankId).get();
        if(bank!=null)
            return new ResponseEntity(bankRepository.findById(bankId), HttpStatus.FOUND);
        return new ResponseEntity("Bank not found", HttpStatus.INTERNAL_SERVER_ERROR);
    }

    public ResponseEntity<List<Branch>> getAllBankBranches(Integer bankId) {
        Bank bank = bankRepository.findById(bankId).get();
        return new ResponseEntity<>(branchRepository.findByBank(bank), HttpStatus.OK);
//        List <Branch> allBranch = branchRepository.findAll();
//        List<Branch> branchByBank = new ArrayList<>();
//        for(Branch br : allBranch){
//            if(br.getBank().getBankId() == bankId)
//                branchByBank.add(br);
//        }
//        return new ResponseEntity<>(branchByBank,HttpStatus.OK);

    }

    public ResponseEntity<List<Customer>> getAllBankCustomers(Integer bankId) {
        Bank bank = bankRepository.findById(bankId).get();
        return new ResponseEntity<>(customerRepository.findByBank(bank), HttpStatus.OK);
    }

    public ResponseEntity<String> updateBank(Integer bankId, String bankName, String customerCare) {
        Bank bank = bankRepository.findById(bankId).orElse(null);
        if(bank != null){
            bank.setBankName(bankName);
            bank.setCustomerCare(customerCare);
            bankRepository.save(bank);
            return ResponseEntity.ok("Bank updated successfully");
        }
        return new ResponseEntity("Bank not found", HttpStatus.INTERNAL_SERVER_ERROR);
    }

    public ResponseEntity<String> deleteBank(Integer bankId) {
        Bank bank = bankRepository.findById(bankId).orElse(null);
        if(bank != null){
            bankRepository.delete(bank);
            return ResponseEntity.ok("Bank deleted successfully");
        }
        return new ResponseEntity("Bank not found", HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
