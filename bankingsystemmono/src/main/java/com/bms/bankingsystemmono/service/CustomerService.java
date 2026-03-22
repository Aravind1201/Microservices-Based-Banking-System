package com.bms.bankingsystemmono.service;

import com.bms.bankingsystemmono.model.Bank;
import com.bms.bankingsystemmono.model.Customer;
import com.bms.bankingsystemmono.repo.BankRepository;
import com.bms.bankingsystemmono.repo.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    @Autowired
    BankRepository bankRepository;

    @Autowired
    CustomerRepository customerRepository;

    public ResponseEntity<String> createCustomer(String firstName, String middleName, String lastName, String address, Long phone, Integer bankId) {
        Bank bank = bankRepository.findById(bankId).orElse(null);
        if(bank != null){
            Customer customer = new Customer();
            customer.setFirstName(firstName);
            customer.setMiddleName(middleName);
            customer.setLastName(lastName);
            customer.setAddress(address);
            customer.setPhone(phone);
            customer.setBank(bank);
            customerRepository.save(customer);
            return ResponseEntity.ok("Customer created successfully");
        }
        return new ResponseEntity("Bank not found", HttpStatus.INTERNAL_SERVER_ERROR);
    }

    public ResponseEntity<String> deleteCustomer(Integer customerId) {
        Customer customer = customerRepository.findById(customerId).orElse(null);
        if(customer != null){
            customerRepository.delete(customer);
            return ResponseEntity.ok("Customer deleted successfully");
        }
        return new ResponseEntity("Customer not found", HttpStatus.INTERNAL_SERVER_ERROR);
    }

    public ResponseEntity<Customer> getCustomer(Integer customerId) {
        return new ResponseEntity<>(customerRepository.findById(customerId).orElse(null), HttpStatus.OK);
    }

    public ResponseEntity<List<Customer>> getCustomerByBank(Integer bankId) {
        Bank bank = bankRepository.findById(bankId).orElse(null);
        if(bank != null){
            return new ResponseEntity<>(customerRepository.findByBank(bank), HttpStatus.OK);
        }
        return new ResponseEntity("Bank not found", HttpStatus.INTERNAL_SERVER_ERROR);
    }

    public ResponseEntity<String> updateCustomer(Integer customerId, String firstName, String middleName, String lastName, String address, Long phone) {
        Customer customer = customerRepository.findById(customerId).orElse(null);
        if(customer != null){
            customer.setFirstName(firstName);
            customer.setMiddleName(middleName);
            customer.setLastName(lastName);
            customer.setAddress(address);
            customer.setPhone(phone);
            customerRepository.save(customer);
            return ResponseEntity.ok("Customer updated successfully");
        }
        return new ResponseEntity("Customer not found", HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
