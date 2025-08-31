package com.ofss.demo.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ofss.demo.beans.Transaction;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface TransactionRepository extends JpaRepository<Transaction, Integer> {

    // Option 1: By date range
    List<Transaction> findByCustomer_CustomerIdAndTransactionDateBetween(
            int customerId, LocalDateTime startDate, LocalDateTime endDate);

    // Option 2: Using Oracle EXTRACT for Month/Year
    @Query("SELECT t FROM Transaction t " +
           "WHERE t.customer.customerId = :customerId " +
           "AND EXTRACT(MONTH FROM t.transactionDate) = :month " +
           "AND EXTRACT(YEAR FROM t.transactionDate) = :year")
    List<Transaction> findByCustomerAndMonthYear(
            @Param("customerId") int customerId,
            @Param("month") int month,
            @Param("year") int year);
}
