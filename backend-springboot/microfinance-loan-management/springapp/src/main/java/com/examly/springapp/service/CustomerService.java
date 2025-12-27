package com.examly.springapp.service;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Customer;
import com.examly.springapp.repository.CustomerRepo;

@Service
public class CustomerService {

    private final CustomerRepo repo;

    public CustomerService(CustomerRepo repo) {
        this.repo = repo;
    }

    // Day8_testAddCustomer
    public Customer addCustomer(Customer customer) {
        return repo.save(customer);
    }
    public List<Customer> getAllCustomers() {
        return repo.findAll();
    }
    public Customer getCustomerById(int id) {
        return repo.findById(id).orElse(null);
    }
    public Customer updateCustomer(int id, Customer customer) {
        Customer existing = repo.findById(id).orElse(null);
        if (existing == null)
            return null;
        existing.setCustomerName(customer.getCustomerName());
        existing.setEmail(customer.getEmail());
        existing.setPhone(customer.getPhone()); 

        return repo.save(existing);
    }
    public void deleteCustomer(int id) {
        repo.deleteById(id);
    }
    public Page<Customer>getCustomerswithpagination(int page,int size){
       return repo.findAll(PageRequest.of(page, size, Sort.by("customerId").ascending()));
    }
    public Customer getCustomerByEmail(String email){
        return repo.findByEmail(email).orElse(null);
    }
    public List<Customer>getCustomersByCreditScore(double score){
        return repo.findByCreditScoreGreaterThanEqual(score);
    }
} 