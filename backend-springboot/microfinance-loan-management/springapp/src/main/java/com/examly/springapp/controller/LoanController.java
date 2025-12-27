package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Loan;
import com.examly.springapp.repository.LoanRepo;

@RestController
@RequestMapping("api/loans")
public class LoanController {
    @Autowired
    private final LoanRepo repo;
    public LoanController(LoanRepo repo){
        this.repo=repo;
    }
    @PostMapping
    public ResponseEntity<Loan>addLoan(@RequestBody Loan loan){
        return new ResponseEntity<>(repo.save(loan),HttpStatus.CREATED);
    }
    @GetMapping
    public ResponseEntity<List<Loan>>getAllLoans(){
        return new ResponseEntity(repo.findAll(),HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<Loan>getLoanById(@PathVariable long id){
        Loan loan=repo.findById(id).orElse(null);
        if(loan==null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(loan,HttpStatus.OK);
    }
    @PutMapping("/{id}")
    public ResponseEntity<Loan>updateLoan(@PathVariable long id,@RequestBody Loan loan){
        Loan existing=repo.findById(id).orElse(null);
        if(existing==null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        existing.setLoanAmount(loan.getLoanAmount());;
        existing.setInterestRate(loan.getInterestRate());
        existing.setTenureMonths(loan.getTenureMonths());
        existing.setStatus(loan.getStatus());
        existing.setCustomer(loan.getCustomer());
        existing.setLoanType(loan.getLoanType());
        return new ResponseEntity<>(repo.save(existing),HttpStatus.OK);
    }
    @GetMapping("/status/{status}")
    public ResponseEntity<?>getLoanByStatus(@PathVariable String status){
        List<Loan> loans=repo.findByStatus(status);
        if(loans.isEmpty()){
            return ResponseEntity
                    .status(HttpStatus.NO_CONTENT)
                    .body("No loans found with status: "+status);
        }
        return ResponseEntity.ok(loans);
    }
}
