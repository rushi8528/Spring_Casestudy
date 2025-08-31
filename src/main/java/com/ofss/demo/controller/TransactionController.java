package com.ofss.demo.controller;

import com.ofss.demo.beans.Transaction;
import com.ofss.demo.service.TransactionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService service;

    public TransactionController(TransactionService service) {
        this.service = service;
    }

    @GetMapping
    public List<Transaction> getAll() {
        return service.getAllTransactions();
    }

    @GetMapping("/{id}")
    public Transaction getById(@PathVariable int id) {
        return service.getTransactionById(id);
    }

    @PostMapping
    public Transaction add(@RequestBody Transaction transaction) {
        return service.addTransaction(transaction);
    }

    @PutMapping("/{id}")
    public Transaction update(@PathVariable int id, @RequestBody Transaction transaction) {
        return service.updateTransaction(id, transaction);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable int id) {
        service.deleteTransaction(id);
    }
    
    @PostMapping("/buy")
    public Transaction buyProduct(
            @RequestParam int customerId,
            @RequestParam String productCode,
            @RequestParam int quantity) {
        return service.buyProduct(customerId, productCode, quantity);
    }
}
