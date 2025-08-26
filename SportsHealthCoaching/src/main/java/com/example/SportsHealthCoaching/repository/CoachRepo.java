package com.example.SportsHealthCoaching.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.SportsHealthCoaching.entity.Coach;

public interface CoachRepo extends JpaRepository<Coach, Long> {
	

}
