package com.crud_fullstack.Controller;

import com.crud_fullstack.Entity.Customer;
import com.crud_fullstack.service.CustomerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
//hppt://localhost:8080/api/customer
@RequestMapping("/api/customer")
@CrossOrigin(origins = "http://localhost:4200")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    //hppt://localhost:8080/api/customer
    @PostMapping
    public Customer save(@RequestBody Customer customer){
        return customerService.save(customer);
    }

    //hppt://localhost:8080/api/customer
    @GetMapping
    public List<Customer> findAll(){
        return customerService.findAll();
    }

    //hppt://localhost:8080/api/customer/{id}
    @GetMapping("/{id}")
    public Customer findById(@PathVariable Integer id){
        return customerService.findById(id);
    }

    //hppt://localhost:8080/api/customer/{id}
    @DeleteMapping("/{id}")
    public void deleteById(@PathVariable Integer id){
        customerService.deleteId(id);
    }

    //hppt://localhost:8080/api/customer
    @PutMapping
    public Customer updateCustomer(@RequestBody Customer customer){
        Customer customerDb = customerService.findById(customer.getId());
        customerDb.setFirstName(customer.getFirstName());
        customerDb.setLastName(customer.getLastName());
        customerDb.setEmail(customer.getEmail());
        return customerService.update(customerDb);
    }
}
