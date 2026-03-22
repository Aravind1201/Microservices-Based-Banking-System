package com.bms.bankingsystemmono.controller;

import com.bms.bankingsystemmono.model.Customer;
import com.bms.bankingsystemmono.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/api/customer")
public class CustomerController {

    @Autowired
    CustomerService customerService;

    @PostMapping("/create")
    public ResponseEntity<String> createCustomer(@RequestBody Customer customerdata, @RequestParam Integer bankId) {
        return customerService.createCustomer(customerdata.getFirstName(), customerdata.getMiddleName(), customerdata.getLastName(), customerdata.getAddress(), customerdata.getPhone(), bankId);
    }

    @PostMapping("/update/{customerId}")
    public ResponseEntity<String> updateCustomer(@RequestBody Customer customerdata, @PathVariable Integer customerId) {
        return customerService.updateCustomer(customerId, customerdata.getFirstName(), customerdata.getMiddleName(), customerdata.getLastName(), customerdata.getAddress(), customerdata.getPhone());
    }

    @GetMapping("/get/{customerId}")
    public ResponseEntity<Customer> getCustomer(@PathVariable Integer customerId) {
        return customerService.getCustomer(customerId);
    }

    @DeleteMapping("/delete/{customerId}")
    public ResponseEntity<String> deleteCustomer(@PathVariable Integer customerId) {
        return customerService.deleteCustomer(customerId);
    }

    @GetMapping("/customerByBank/{bankId}")
    public ResponseEntity<?> getCustomerByBank(@PathVariable Integer bankId) {
        return customerService.getCustomerByBank(bankId);
    }


}
