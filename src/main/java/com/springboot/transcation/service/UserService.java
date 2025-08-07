package com.springboot.transcation.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.springboot.transcation.model.User;
import com.springboot.transcation.repository.UserRepository;

@Service
public class UserService {
	
	private UserRepository userRepository;
	
	private ProgrammingApproachUsingPlatformTransactionManager platformTransactionManager;
	
	private ProgrammingApproachUsingTranscationTemplate approachUsingTranscationTemplate;
	
	public UserService(UserRepository userRepository,
			ProgrammingApproachUsingPlatformTransactionManager platformTransactionManager,
			ProgrammingApproachUsingTranscationTemplate approachUsingTranscationTemplate) {
		this.userRepository = userRepository;
		this.platformTransactionManager = platformTransactionManager;
		this.approachUsingTranscationTemplate = approachUsingTranscationTemplate;
	}
	//Declarative (Recommended for Most Cases) – using @Transactional
	@Transactional(transactionManager = "transactionManager" , propagation = Propagation.REQUIRED,isolation = Isolation.DEFAULT)
	public User save(User user) {
		
		approachUsingTranscationTemplate.saveUser(user);
		
		return userRepository.save(user);
	}
	
	

	public List<User> findAll() {
		return userRepository.findAll();
	}

	public User update(User user) {
		platformTransactionManager.updateUser();
		return userRepository.save(user);
	}
	
	

}
