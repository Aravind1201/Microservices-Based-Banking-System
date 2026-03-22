package com.bms.bankingsystemmono.repo;

import com.bms.bankingsystemmono.model.Bank;
import com.bms.bankingsystemmono.model.Branch;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BranchRepository extends JpaRepository<Branch, Integer> {
//    @Query(value = "select * from Branch br where br.Bank.bankId = :bankId",nativeQuery = true)
    List<Branch> findByBank(Bank bank);
}
