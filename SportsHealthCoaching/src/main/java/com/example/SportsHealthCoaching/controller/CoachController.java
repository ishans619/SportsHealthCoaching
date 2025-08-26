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

import com.example.SportsHealthCoaching.entity.Coach;
import com.example.SportsHealthCoaching.service.CoachService;

@RestController
@RequestMapping("/api/coach")
public class CoachController {
	
	@Autowired
	private CoachService service;
	
	@PostMapping
	public ResponseEntity<Coach> create(@RequestBody Coach coach){
		Coach newCoach = service.createCoach(coach);
		return ResponseEntity.status(HttpStatus.CREATED).body(newCoach);
	}
	
	@GetMapping
	public ResponseEntity<List<Coach>> getAll(){
		List<Coach> allCoach = service.getAll();
		return ResponseEntity.ok(allCoach);
	}
	
	@GetMapping("/byid")
	public ResponseEntity<Coach> getById(@RequestParam Long id){
		Coach coach = service.getById(id);
		return ResponseEntity.ok(coach);
	}

}
