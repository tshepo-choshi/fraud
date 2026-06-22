package com.example.fraudapp.repository;

import com.example.fraudapp.enums.Category;
import com.example.fraudapp.enums.Status;
import com.example.fraudapp.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface TransactionRepository extends JpaRepository<Transaction, Long> {
    List<Transaction> findByAccountId(String accountId);
    List<Transaction> findByAccountIdAndCategory(String accountId, String category);
    List<Transaction> findByStatus(Status status);

//    @Query("SELECT t FROM Transaction t WHERE t.accountId = :accountId " +
//            "AND t.category = :category " +
//            "AND t.amount < :maxAmount " +
//            "AND t.timestamp >= :windowStart")
//    List<Transaction> findRecentLowValueTransactions(
//            @Param("accountId") String accountId,
//            @Param("category") Category category,
//            @Param("maxAmount") BigDecimal maxAmount,
//            @Param("windowStart") LocalDateTime windowStart
//    );
}
