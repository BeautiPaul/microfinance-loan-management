package com.examly.springapp.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.Customer;
import com.examly.springapp.service.CustomerService;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {
    private final CustomerService service;
    public CustomerController(CustomerService service) {
        this.service = service;
    }
    @PostMapping
    public ResponseEntity<Customer> addCustomer(@RequestBody Customer customer) {
        return new ResponseEntity<>(service.addCustomer(customer), HttpStatus.CREATED);
    }
    @GetMapping
    public ResponseEntity<List<Customer>> getAllCustomers() {
        return new ResponseEntity<>(service.getAllCustomers(), HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Customer> getCustomerById(@PathVariable int id) {
        Customer customer = service.getCustomerById(id);
        if (customer == null)
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(customer, HttpStatus.OK);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Customer> updateCustomer(
            @PathVariable int id,
            @RequestBody Customer customer) {

        Customer updated = service.updateCustomer(id, customer);
        if (updated == null)
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);

        return new ResponseEntity<>(updated, HttpStatus.OK);
    }
     @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable int id) {
        service.deleteCustomer(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
    @GetMapping("/page/{page}/{size}")
    @ResponseStatus(HttpStatus.OK)
    public Page<Customer>getCustomerswithpagination(@PathVariable int page,@PathVariable int size){
        return service.getCustomerswithpagination(page,size);
    }
    @GetMapping("/email/{email}")
    public ResponseEntity<?>getCustomerByEmail(@PathVariable String email){
        Customer customer=service.getCustomerByEmail(email);
        if(customer==null){
            return ResponseEntity
            .status(HttpStatus.NOT_FOUND)
            .body("Customer not found with email: "+email);
        }
        return ResponseEntity.ok(customer);
    }
    @GetMapping("/creditScore/{score}")
    public ResponseEntity<?>getCustomersByCreditScore(@PathVariable double score){
        List<Customer>customers=service.getCustomersByCreditScore(score);
        if(customers.isEmpty()){
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("No customers found with credit score >= "+score);
        }
        return ResponseEntity.ok(customers);
    }
}