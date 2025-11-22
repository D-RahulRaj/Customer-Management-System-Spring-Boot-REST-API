package com.customer.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class CustomerDetailsDto {

	private String name;
	private String emailid;
	private String password;
	private long mobilenumber;
	private String gender;
	private String address;
	
}
