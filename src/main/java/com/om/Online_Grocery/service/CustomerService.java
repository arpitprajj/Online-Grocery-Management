package com.om.Online_Grocery.service;

import com.om.Online_Grocery.entity.Customer;
import com.om.Online_Grocery.repository.CustomerRepo;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepo customerRepo;

    public CustomerService(CustomerRepo customerRepo) {
        this.customerRepo = customerRepo;
    }


    public Customer createCustomer(Customer customer) {
        return customerRepo.save(customer);
    }


    public Customer getCustomerById(String id) {
        return customerRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));
    }

    // Get All
    public List<Customer> getAllCustomers() {
        return customerRepo.findAll();
    }


    public Customer updateCustomer(String id, Customer updatedCustomer) {

        Customer existingCustomer = customerRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Customer not found"));

        existingCustomer.setName(updatedCustomer.getName());
        existingCustomer.setEmail(updatedCustomer.getEmail());
        existingCustomer.setAddress(updatedCustomer.getAddress());
        existingCustomer.setPhoneNo(updatedCustomer.getPhoneNo());

        return customerRepo.save(existingCustomer);
    }


    public void deleteCustomer(String id) {
        customerRepo.deleteById(id);
    }
}