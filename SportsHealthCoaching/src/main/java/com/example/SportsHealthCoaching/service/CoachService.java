package com.example.SportsHealthCoaching.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.example.SportsHealthCoaching.entity.Coach;
import com.example.SportsHealthCoaching.repository.CoachRepo;

@Service
public class CoachService {
	
	@Autowired
	private CoachRepo repo;
	
	public Coach createCoach(Coach coach) {
		return repo.save(coach);
	}
	
	public List<Coach> getAll(){
		List<Coach> allCoaches = repo.findAll(Sort.by(Sort.Direction.ASC, "id"));
		return allCoaches;
	}
	
	public Coach getById(Long id) {
		Optional<Coach> coach = repo.findById(id);
		if(coach.isPresent()) {
			return coach.get();
		}
		return null;
	}
}
