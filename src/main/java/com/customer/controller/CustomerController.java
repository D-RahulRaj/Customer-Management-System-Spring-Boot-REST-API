package com.customer.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import com.customer.CustomerManagmentSystemByUsingSpringBootApplication;
import com.customer.dto.CustomerDetailsDto;
import com.customer.service.CustomerService;

//@Controller
//@ResponseBody
/*It is the combination of controller and ResponseBody 
 * It is used to specify the class is used toHandle the Request And Response
 * It is also used to convert the Response in the form of JSON(JAVA SCRIPT OBJECT NOTATION)
 * format*/
@RestController
@CrossOrigin("*") // Accepting request from a particuler server, If we use '*' it will accept request from all servers
public class CustomerController {

	@Autowired
    CustomerService customerService;
  
	/*PostMapping is used to create the API to handle the POST or Insertion REQUUEST*/
	@PostMapping("/customerRegistration")
	public ResponseEntity<String> customerRegistrationPage(@RequestBody CustomerDetailsDto customerDetailsDto) {
		return customerService.customerRegistration(customerDetailsDto);
	}
	/*@PutMapping is used to create the API to handle the PUT or UPDATE REQUSET
	 * localhost:8080:updateDetails/sona@gmail.com
	 * */
	
	@PutMapping("/updateDetails/{emailid}")
	public String updateCustomerDetails(@RequestParam("customeremailid") String emailid) {
		System.out.println(emailid);
		return "Update Successfully...";
	}
	/*@GetMapping is used to create the API to handle the GET or Selection REQUEST
	 * 
	 * --> If the data is sent as a request for get or select operationthe data is sent in the 
	 * 	   form of Query String or PathParam
	 * --> If it is Query String the data is sent as a request by storinng keys with in the URL
	 * Syntax :- localhost:8080/API?Key=vaue
	 * --> f it is more then one value the first key and value shoulld ens with & operator
	 * Syntax :- localhoost:8080/API?Key1=value1& key2=value2 
	 *     
	 *localhost:8080/getAllCustomerDetails?customeremailid=rahul@gmail.com&customerpassword=1234*/
	
	@GetMapping("/getAllCustomerDetails")
	public String getCustomerDetailsByUsingEmailidAndPassword (
			@RequestParam("customeremailid") String emailid,
			@RequestParam("customerpassword") String password ) {
		System.out.println("Email Id : "+emailid);
		
		System.out.println("Password : "+password);
		return "Selected Successfully...";
	}
	
	/*@DeleteMapping is used to create the API to handle the Delete or Deletion REQUEST
	 * REQUEST
	 *--> If the data is sent as a request for DELETE operation the data is sent in the form of
	 *   Query String or Pathparam
	 *--> If it is Pathparam the data which is sent as a request should not be stored in the keyas,
	 *    but the API which is taking the request should store the value in the key.
	 *    Syntax :- Sending the data as a request through the Pathparam :
	 *              localhost:8080/deleteDetails/value/value
	 *            > Getting the data as a request through the Pathparam
	 *            @DeleteMapping("/deleteDetails/{emailid}")  
	 *            
	 *--> @PathVariable is used to get values from the Pathparam and map the values into variable
	 * it is the argument or parameter annotation which can take String as an argument
	 * Syntax :- @PathVariable("key which we used to store  the value")
	 * @Requestparam is used to get values from the Query String and map the values into variable 
	 *  it is th eargument or parameter annotation which can take String as an argument
	 *  @RequesrParam("key whuch we used to store the value)
	 *  
	 *  
	 * localhoost:8080/deleteDetails/raj@gmail.com
	*/
	
	@DeleteMapping("/deleteDetails/{emailid}/{mobilenumber}")
	public String deleteCustomerById(@PathVariable("emailid") String emailid,
			@PathVariable("mobilenumber") long mobilenumber) {
		System.out.println("EmailId : "+emailid);
		return "Deleted Successfully...";

	}
	
	// 1) Create an API to get all the customrer details
	// 2) Create an API to get all the customrer details By Name
}
