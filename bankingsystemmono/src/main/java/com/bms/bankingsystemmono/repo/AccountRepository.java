package com.bms.bankingsystemmono.repo;

import com.bms.bankingsystemmono.model.Account;
import com.bms.bankingsystemmono.model.Branch;
import com.bms.bankingsystemmono.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AccountRepository extends JpaRepository<Account, Integer>{
    List<Account> findByCustomer(Customer customer);

    List<Account> findByBranch(Branch branch);

    Account findByAccountNum(Long accNum);
}
