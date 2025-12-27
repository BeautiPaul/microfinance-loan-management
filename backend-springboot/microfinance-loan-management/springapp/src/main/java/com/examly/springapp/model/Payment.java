package com.examly.springapp.model;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Entity
@Table(name="payments")
public class Payment {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private long paymentId;
    @Column
    private double amount;
    @Column
    @Temporal(TemporalType.DATE)
    private Date paymentDate;
    @ManyToOne
    @JoinColumn(name="loan_id",nullable=false)
    private Loan loan;
    public long getPaymentId(){
        return paymentId;
    }
    public void setPaymentId(long paymentId){
        this.paymentId=paymentId;
    }
    public double getAmount(){
        return amount;
    }
    public void setAmount(double amount){
        this.amount=amount;
    }
    public Date getPaymentDate(){
        return paymentDate;
    }
    public void setPaymentDate(Date paymentDate){
        this.paymentDate=paymentDate;
    }
    public Loan getLoan(){
        return loan;
    }
    public void setLoan(Loan loan){
        this.loan=loan;
    }
    public Payment(){

    }
}
