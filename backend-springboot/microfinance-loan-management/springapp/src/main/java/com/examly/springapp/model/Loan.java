package com.examly.springapp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="loans")
public class Loan {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private long loanId;
    @Column
    private double loanAmount;
    @Column
    private double interestRate;
    @Column
    private int tenureMonths;
    @Column
    private String status;
    @ManyToOne
    @JoinColumn(name="customer_id",nullable=false)
    private Customer customer;
    @ManyToOne
    @JoinColumn(name="loan_type_id",nullable=false)
    private LoanType loanType;
    public long getLoanId(){
        return loanId;
    }
    public void setLoanId(long loanId){
        this.loanId=loanId;
    }
    public double getLoanAmount(){
        return loanAmount;
    }
    public void setLoanAmount(double loanAmount){
        this.loanAmount=loanAmount;
    }
    public double getInterestRate(){
        return interestRate;
    }
    public void setInterestRate(double interestRate){
        this.interestRate=interestRate;
    }
    public int getTenureMonths(){
        return tenureMonths;
    }
    public void setTenureMonths(int tenureMonths){
        this.tenureMonths=tenureMonths;
    }
    public String getStatus(){
        return status;
    }
    public void setStatus(String status){
        this.status=status;
    }
    public Customer getCustomer(){
        return customer;
    }
    public void setCustomer(Customer customer){
        this.customer=customer;
    }
    public LoanType getLoanType(){
        return loanType;
    }
    public void setLoanType(LoanType loanType){
        this.loanType=loanType;
    }
    public Loan(){

    }
}
