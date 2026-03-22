package com.bms.bankingsystemmono.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Bank {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer bankId;
    @Column(unique = true)
    private String bankName;
    private String CustomerCare;

    public Bank(String bankName, String CustomerCare) {
        this.bankName = bankName;
        this.CustomerCare = CustomerCare;
    }

    public Integer getBankId() {
        return bankId;
    }

    public void setBankId(Integer bankId) {
        this.bankId = bankId;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(String bankName) {
        this.bankName = bankName;
    }

    public String getCustomerCare() {
        return CustomerCare;
    }

    public void setCustomerCare(String CustomerCare) {
        this.CustomerCare = CustomerCare;
    }
}
