package com.bms.bankingsystemmono.repo;

import com.bms.bankingsystemmono.model.Bank;
import com.bms.bankingsystemmono.model.Branch;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BankRepository extends JpaRepository<Bank, Integer> {

}
