package com.springboot.transcation.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.transcation.model.User;
import com.springboot.transcation.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {
	
	private UserService userService;
	
	
	public UserController(UserService userService) {
		super();
		this.userService = userService;
	}

	@PostMapping
	public User save(User user) {
		return userService.save(user);
	}
	
	@GetMapping
	public List<User> getAll() {
		return userService.findAll();
	}
	
	
	@PutMapping
	public User update(User user) {
		return userService.update(user);
	}

}
