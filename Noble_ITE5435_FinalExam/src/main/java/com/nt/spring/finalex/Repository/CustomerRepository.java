package com.nt.spring.finalex.Repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.nt.spring.finalex.model.Customer;

public interface CustomerRepository 
    extends MongoRepository<Customer, String> {
}
