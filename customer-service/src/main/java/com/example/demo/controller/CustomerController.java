
package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dao.CustomerDao;
import com.example.demo.model.Customer;

@RestController
@RequestMapping("/customer")
public class CustomerController {

    private final CustomerDao customerDao;

    public CustomerController(CustomerDao customerDao) {
        this.customerDao = customerDao;
    }

    @PostMapping
    public String addCustomer(@ModelAttribute Customer customer) {

        customerDao.save(customer);

        return "Customer added successfully";
    }

    @GetMapping
    public List<Customer> getAllCustomers() {
        return customerDao.findAll();
    }

    
    @GetMapping("/{id}")
    public Object getCustomerById(@PathVariable("id") int id) {

        Customer customer = customerDao.findById(id).orElse(null);

        if (customer == null) {
            return "Customer not found";
        }

        return customer;
    }

    
    @PutMapping("/{id}")
    public String updateCustomer(@PathVariable("id") int id,@ModelAttribute Customer customer)
             {

        Customer c = customerDao.findById(id).orElse(null);

        if (c == null) 
        {
            return "Customer not found";
        }

        c.setName(customer.getName());
        c.setEmail(customer.getEmail());
        c.setMobile(customer.getMobile());

        customerDao.save(c);

        return "Customer updated successfully";
    }

 
    @DeleteMapping("/{id}")
    public String deleteCustomer(@PathVariable("id") int id) 
    {

        if (customerDao.existsById(id)) 
        {
        	customerDao.deleteById(id);
            return "Customer deleted successfully";
            
        }
        return "Customer not found";
        
    }
}
