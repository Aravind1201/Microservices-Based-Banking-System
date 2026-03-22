package com.bms.bankingsystemmono.controller;

import com.bms.bankingsystemmono.model.Branch;
import com.bms.bankingsystemmono.service.BranchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/api/branch")
public class BranchController {

    @Autowired
    BranchService branchService;

    @PostMapping("/create")
    public ResponseEntity<String> createBranch(@RequestBody Branch branchData, @RequestParam  Integer bankId) {
        return branchService.createBranch(branchData.getBranchId(), branchData.getBranchName(),branchData.getBranchAddress(), bankId);
    }

    @PutMapping("/updateBranch/{branchId}")
    public ResponseEntity<String> updateBranch(@PathVariable Integer branchId, @RequestBody Branch branchData) {
        return branchService.updateBranch(branchId, branchData.getBranchName(), branchData.getBranchAddress());
    }

    @DeleteMapping("/deleteBranch/{branchId}")
    public ResponseEntity<String> deleteBranch(@PathVariable Integer branchId) {
        return branchService.deleteBranch(branchId);
    }

    @GetMapping("/getBranch/{branchId}")
    public ResponseEntity<Branch> getBranch(@PathVariable Integer branchId) {
        return branchService.getBranch(branchId);
    }

    @GetMapping("/getBranchByBank/{bankId}")
    public ResponseEntity<List<Branch>> getBranchByBank(@PathVariable Integer bankId) {
        return branchService.getBranchByBank(bankId);
    }

}
