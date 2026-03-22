package com.bms.bankingsystemmono.model;

import jakarta.persistence.criteria.CriteriaBuilder;

import java.util.Date;

public class TransactionDto {
    private Long accNum;
    private Long toAccNum;
    private Double amount;
    private String password;
    private Date beginDate;
    private Date endDate;
    private Integer numOfDays;

    public Long getAccNum() {
        return accNum;
    }

    public void setAccNum(Long accNum) {
        this.accNum = accNum;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Date getBeginDate() {
        return beginDate;
    }

    public void setBeginDate(Date beginDate) {
        this.beginDate = beginDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }
    public Long getToAccNum() {
        return toAccNum;
    }
    public void setToAccNum(Long toAccNum) {
        this.toAccNum = toAccNum;
    }
    public Integer getNumOfDays() {
        return numOfDays;
    }
    public void setNumOfDays(Integer numOfDays) {
        this.numOfDays = numOfDays;
    }
}
