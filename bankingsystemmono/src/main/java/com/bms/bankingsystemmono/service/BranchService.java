package com.bms.bankingsystemmono.service;

import com.bms.bankingsystemmono.model.Bank;
import com.bms.bankingsystemmono.model.Branch;
import com.bms.bankingsystemmono.repo.BankRepository;
import com.bms.bankingsystemmono.repo.BranchRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BranchService {

    @Autowired
    BankRepository bankRepository;

    @Autowired
    BranchRepository branchRepositoty;

    public ResponseEntity<String> createBranch(Integer branchId, String branchName, String branchAddress, Integer bankId) {

        Bank bank = bankRepository.findById(bankId).get();

        Branch branch = new Branch(branchName, branchAddress, bank);

        try {
            branchRepositoty.save(branch);
            return ResponseEntity.ok("Branch created successfully");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Branch creation failed");
        }
    }

    public ResponseEntity<String> updateBranch(Integer branchId, String branchName, String branchAddress) {
        Branch branch = branchRepositoty.findById(branchId).orElse(null);
        if(branch != null){
            branch.setBranchName(branchName);
            branch.setBranchAddress(branchAddress);
            branchRepositoty.save(branch);
            return ResponseEntity.ok("Branch updated successfully");
        }
        return new ResponseEntity("Branch not found", HttpStatus.INTERNAL_SERVER_ERROR);
    }

    public ResponseEntity<String> deleteBranch(Integer branchId) {
        Branch branch = branchRepositoty.findById(branchId).orElse(null);
        if(branch != null){
            branchRepositoty.delete(branch);
            return ResponseEntity.ok("Branch deleted successfully");
        }
        return new ResponseEntity("Branch not found", HttpStatus.INTERNAL_SERVER_ERROR);
    }

    public ResponseEntity<Branch> getBranch(Integer branchId) {
        return new ResponseEntity<>(branchRepositoty.findById(branchId).orElse(null), HttpStatus.OK);
    }

    public ResponseEntity<List<Branch>> getBranchByBank(Integer bankId) {
        Bank bank = bankRepository.findById(bankId).orElse(null);
        if(bank != null){
            return new ResponseEntity<>(branchRepositoty.findByBank(bank), HttpStatus.OK);
        }
        return new ResponseEntity("Bank not found", HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
