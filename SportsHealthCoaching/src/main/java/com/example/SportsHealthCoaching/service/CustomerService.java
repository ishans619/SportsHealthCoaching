package com.example.SportsHealthCoaching.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.SportsHealthCoaching.entity.Coach;
import com.example.SportsHealthCoaching.entity.Customer;
import com.example.SportsHealthCoaching.repository.CoachRepo;
import com.example.SportsHealthCoaching.repository.CustomerRepo;

@Service
public class CustomerService {
	
	@Autowired
	private CustomerRepo repo;
	@Autowired
	private CoachRepo coachRepo;
	
	public Customer createCustomer(Customer cust) {
		if(cust.getCoach() != null && cust.getCoach().getId() != null) {
			Coach coach = coachRepo.findById(cust.getCoach().getId()).orElseThrow(() -> new RuntimeException("not found the coach"));
			cust.setCoach(coach);
		}
		return repo.save(cust);
	}
	
	public List<Customer> getAll(){
		List<Customer> allCustomers = repo.findAll(Sort.by(Sort.Direction.ASC, "id"));
		return allCustomers;
	}
	
	public Customer getById(Long id) {
		Optional<Customer> customer = repo.findById(id);
		if(customer.isPresent()) {
			return customer.get();
		}
		return null;
	}
}
