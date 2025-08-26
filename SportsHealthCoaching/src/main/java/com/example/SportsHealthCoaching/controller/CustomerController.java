package com.example.SportsHealthCoaching.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.SportsHealthCoaching.entity.Customer;
import com.example.SportsHealthCoaching.service.CustomerService;

@RestController
@RequestMapping("/api/customer")
public class CustomerController {
	
	@Autowired
	private CustomerService service;
	
	@PostMapping
	public ResponseEntity<Customer> create(@RequestBody Customer cust){
		Customer newCust = service.createCustomer(cust);
		return ResponseEntity.status(HttpStatus.CREATED).body(newCust);
	}
	
	@GetMapping
	public ResponseEntity<List<Customer>> getAll(){
		List<Customer> allCust = service.getAll();
		return ResponseEntity.ok(allCust);
	}
	
	@GetMapping("/byid")
	public ResponseEntity<Customer> getById(@RequestParam Long id){
		Customer cust = service.getById(id);
		return ResponseEntity.ok(cust);
	}

}
