package com.crud_fullstack.service;

import com.crud_fullstack.Entity.Customer;

import java.util.List;

public interface CustomerService {

    Customer save(Customer customer);
    List<Customer> findAll();
    Customer findById(Integer id);
    void deleteId(Integer id);
    Customer update(Customer customer);
}
