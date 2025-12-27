package com.examly.springapp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="loan_types")
public class LoanType {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private long loanTypeId;
    @Column
    private String typeName;
    @Column
    private String description;
    @Column
    private double interestRate;
    public long getLoanTypeId(){
        return loanTypeId;
    }
    public void setLoanTypeId(long loanTypeId){
        this.loanTypeId=loanTypeId;
    }
    public String getTypeName(){
        return typeName;
    }
    public void setTypeName(String typeName){
        this.typeName=typeName;
    }
    public String getDescription(){
        return description;
    }
    public void setDescription(String description){
        this.description=description;
    }
    public double getInterestRate(){
        return interestRate;
    }
    public void setInterestRate(double interestRate){
        this.interestRate=interestRate;
    }
    public LoanType(){

    }
}
