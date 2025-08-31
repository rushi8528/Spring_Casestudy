package com.ofss.demo.beans;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "TRANSACTION")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int transactionId;

    @ManyToOne
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @ManyToOne
    @JoinColumn(name = "product_code", nullable = false)
    private Product product;

    private LocalDateTime transactionDate;
    private int quantity;
    private double billamount;

    // Constructors
    public Transaction() {}

    public Transaction(Customer customer, Product product,
                       LocalDateTime transactionDate, int quantity, double billamount) {
        this.customer = customer;
        this.product = product;
        this.transactionDate = transactionDate;
        this.quantity = quantity;
        this.billamount = billamount;
    }

    // Getters and Setters
    public int getTransactionId() { return transactionId; }
    public void setTransactionId(int transactionId) { this.transactionId = transactionId; }

    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }

    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }

    public LocalDateTime getTransactionDate() { return transactionDate; }
    public void setTransactionDate(LocalDateTime transactionDate) { this.transactionDate = transactionDate; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public double getBillamount() { return billamount; }
    public void setBillamount(double billamount) { this.billamount = billamount; }

	@Override
	public String toString() {
		return "Transaction [transactionId=" + transactionId + ", customer=" + customer + ", product=" + product
				+ ", transactionDate=" + transactionDate + ", quantity=" + quantity + ", billamount=" + billamount
				+ "]";
	}
    
    
}
