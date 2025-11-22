package com.customer.service;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.customer.dao.CustomerDAO;
import com.customer.dto.CustomerDetailsDto;
import com.customer.entity.CustomerDetails;

@Service
public class CustomerService {
	@Autowired
	ModelMapper mapper;
	@Autowired
	CustomerDAO customerDAO;
	public ResponseEntity<String> customerRegistration(CustomerDetailsDto customerDetailsDto) {
		 CustomerDetails customerDetails = mapper.map(customerDetailsDto, CustomerDetails.class);     
		 CustomerDetails details = customerDAO.insertCustomerDetails(customerDetails);
		 if (details.getCustomerid() > 0) {
			return new ResponseEntity<String>("Registration Successfull..", HttpStatus.CREATED);
		} else {
			return new ResponseEntity<String>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
}
