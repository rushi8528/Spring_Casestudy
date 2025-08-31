package com.ofss.demo.service;

import com.ofss.demo.beans.Transaction;
import com.ofss.demo.dao.TransactionRepository;
import org.springframework.stereotype.Service;

import com.ofss.demo.beans.Customer;
import com.ofss.demo.beans.Product;
import com.ofss.demo.dao.CustomerRepository;
import com.ofss.demo.dao.ProductRepository;

import java.time.LocalDateTime;

import java.util.List;

@Service
public class TransactionService {

	private final TransactionRepository transactionRepo;
    private final CustomerRepository customerRepo;
    private final ProductRepository productRepo;

    public TransactionService(TransactionRepository transactionRepo,
                              CustomerRepository customerRepo,
                              ProductRepository productRepo) {
        this.transactionRepo = transactionRepo;
        this.customerRepo = customerRepo;
        this.productRepo = productRepo;
    }

    public List<Transaction> getAllTransactions() {
        return transactionRepo.findAll();
    }

    public Transaction getTransactionById(int id) {
        return transactionRepo.findById(id).orElse(null);
    }

    public Transaction addTransaction(Transaction transaction) {
        return transactionRepo.save(transaction);
    }

    public Transaction updateTransaction(int id, Transaction transaction) {
        if (transactionRepo.existsById(id)) {
            transaction.setTransactionId(id);
            return transactionRepo.save(transaction);
        }
        return null;
    }

    public void deleteTransaction(int id) {
    	transactionRepo.deleteById(id);
    }
    
    public Transaction buyProduct(int customerId, String productCode, int quantity) {
        Customer customer = customerRepo.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
        Product product = productRepo.findById(productCode)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        double totalAmount = product.getUnitPrice() * quantity;

        // Deduct from balance (optional)
        if (customer.getBalance() < totalAmount) {
            throw new RuntimeException("Insufficient balance!");
        }
        customer.setBalance(customer.getBalance() - totalAmount);
        customerRepo.save(customer);

        // Create transaction
        Transaction transaction = new Transaction();
        transaction.setCustomer(customer);
        transaction.setProduct(product);
        transaction.setTransactionDate(LocalDateTime.now());
        transaction.setQuantity(quantity);
        transaction.setBillamount(totalAmount);

        return transactionRepo.save(transaction);
    }
}

