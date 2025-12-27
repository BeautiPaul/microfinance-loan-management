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

import com.examly.springapp.model.LoanType;
import com.examly.springapp.repository.LoanTypeRepo;

@RestController
@RequestMapping("/api/loantypes")
public class LoanTypeController {
    @Autowired
    private final LoanTypeRepo repo;
    public LoanTypeController(LoanTypeRepo repo){
        this.repo=repo;
    }
    @PostMapping
    public ResponseEntity<LoanType>addLoanType(@RequestBody LoanType loanType){
        return new ResponseEntity<>(repo.save(loanType),HttpStatus.CREATED);
    }
    @GetMapping
    public ResponseEntity<List<LoanType>>getAllLoanTypes(){
        return new ResponseEntity<>(repo.findAll(),HttpStatus.OK);
    }
    @PutMapping("/{id}")
    public ResponseEntity<LoanType>updateLoanType(@PathVariable long id,@RequestBody LoanType loanType){
        LoanType existing=repo.findById(id).orElse(null);
        if(existing==null){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        existing.setTypeName(loanType.getTypeName());
        existing.setDescription(loanType.getDescription());
        existing.setInterestRate(loanType.getInterestRate());
        return new ResponseEntity<>(repo.save(existing),HttpStatus.OK);
    }
}
