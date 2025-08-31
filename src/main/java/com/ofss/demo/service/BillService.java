package com.ofss.demo.service;

import com.ofss.demo.beans.Transaction;
import com.ofss.demo.beans.BillResponse;
import com.ofss.demo.dao.TransactionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BillService {

    private final TransactionRepository transactionRepository;

    public BillService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    // ✅ Get bill by customerId + month/year
    public BillResponse getBillSummary(int customerId, int year, int month, boolean useExtract) {
        List<Transaction> transactions;

        if (useExtract) {
            transactions = transactionRepository.findByCustomerAndMonthYear(customerId, month, year);
        } else {
            LocalDateTime start = LocalDateTime.of(year, month, 1, 0, 0);
            LocalDateTime end = start.plusMonths(1).minusSeconds(1);
            transactions = transactionRepository.findByCustomer_CustomerIdAndTransactionDateBetween(customerId, start, end);
        }

        double total = 0;
        for (Transaction t : transactions) {
            total += t.getBillamount();
        }

        String customerName = transactions.isEmpty() ? "Unknown" : transactions.get(0).getCustomer().getCustomerName();

        return new BillResponse(customerId, customerName, month, year, total);
    }
}
