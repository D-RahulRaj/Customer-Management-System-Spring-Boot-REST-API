package com.customer.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "Customer_Details")
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class CustomerDetails {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int customerid;
	@Column(nullable = false,name = "Customer_Name")
	private String name;
	@Column(nullable = false,unique = true,name = "Customer_Emailid")
	private String emailid;
	@Column(nullable = false,unique = true,name = "Customer_Mobile_Number")
	private long mobilenumber;
	@Column(nullable = false)
	private String gender;
	@Column(nullable = false)
	private String address;
}
