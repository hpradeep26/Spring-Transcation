package com.springboot.transcation.service;

import org.springframework.stereotype.Component;
import org.springframework.transaction.support.TransactionTemplate;

import com.springboot.transcation.exception.BusinessException;
import com.springboot.transcation.model.User;
import com.springboot.transcation.repository.UserRepository;

@Component
public class ProgrammingApproachUsingTranscationTemplate {

	private UserRepository userRepository;

	private TransactionTemplate transactionTemplate;

	public ProgrammingApproachUsingTranscationTemplate(UserRepository userRepository,TransactionTemplate transactionTemplate) {
		this.userRepository = userRepository;
		this.transactionTemplate = transactionTemplate;
	}

	public void saveUser(User user) {
		
		
		transactionTemplate.execute(status -> {
			try {
				if(userRepository.existsByEmail("asad")) {
					throw new BusinessException("User already exists");
				}
				User u = new User();
				u.setEmail(user.getEmail());
				u.setName(user.getEmail());
				userRepository.save(u);
			} catch (BusinessException ex) {
                status.setRollbackOnly(); // manually mark for rollback
                System.out.println("Rolling back due to business rule: " + ex.getMessage());
            } catch (Exception ex) {
                throw new RuntimeException("Unexpected error", ex); // force rollback
            }
			return null;
		});
		
		//transactionTemplate.execute(...)	Starts the transaction
		//status.setRollbackOnly()	Manually mark for rollback only on certain exceptions
		//Catching BusinessException	Prevents auto rollback unless explicitly set
		//Letting other exceptions bubble up	Triggers default rollback behavior
	}


}
