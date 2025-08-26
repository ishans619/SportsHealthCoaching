package com.example.SportsHealthCoaching.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.SportsHealthCoaching.entity.Customer;

public interface CustomerRepo extends JpaRepository<Customer, Long> {
	

}
