package com.customer.dao;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import com.customer.entity.CustomerDetails;
import com.customer.repository.CustomerRepository;

@Repository
public class CustomerDAO {
	@Autowired
	CustomerRepository customerRepository;
	public CustomerDetails insertCustomerDetails(CustomerDetails customerDetails) {
		return customerRepository.save(customerDetails);
	}
}
