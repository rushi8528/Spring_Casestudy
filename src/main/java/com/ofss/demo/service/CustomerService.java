package com.ofss.demo.service;

import com.ofss.demo.beans.Customer;
import com.ofss.demo.dao.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository repo;

    public CustomerService(CustomerRepository repo) {
        this.repo = repo;
    }

    public List<Customer> getAllCustomers() {
        return repo.findAll();
    }

    public Customer getCustomerById(int id) {
        return repo.findById(id).orElse(null);
    }

    public Customer addCustomer(Customer customer) {
        return repo.save(customer);
    }

    public Customer updateCustomer(int id, Customer customer) {
        if (repo.existsById(id)) {
            customer.setCustomerId(id);
            return repo.save(customer);
        }
        return null;
    }

    public void deleteCustomer(int id) {
        repo.deleteById(id);
    }
}
