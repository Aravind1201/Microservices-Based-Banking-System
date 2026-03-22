package com.bms.bankingsystemmono.repo;

import com.bms.bankingsystemmono.model.Account;
import com.bms.bankingsystemmono.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Integer> {
    List<Transaction> findByAccount(Account account);

//    @Query("SELECT t FROM Transaction t WHERE t.account = ?1 AND t.date BETWEEN ?2 AND ?3")
    List<Transaction> findByAccountAndTransactionDateBetween(Account account, Date beginDate, Date endDate);
}
