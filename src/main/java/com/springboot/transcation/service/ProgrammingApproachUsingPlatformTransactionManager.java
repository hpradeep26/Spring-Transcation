package com.springboot.transcation.service;

import org.springframework.stereotype.Component;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.TransactionStatus;
import org.springframework.transaction.support.DefaultTransactionDefinition;

@Component
public class ProgrammingApproachUsingPlatformTransactionManager {
	
	private PlatformTransactionManager transactionManager;

	public ProgrammingApproachUsingPlatformTransactionManager(PlatformTransactionManager platformTransactionManager) {
		this.transactionManager = platformTransactionManager;
	}
	
	public void updateUser() {
		DefaultTransactionDefinition transactionDefinition = new DefaultTransactionDefinition();
		TransactionStatus transactionStatus = transactionManager.getTransaction(transactionDefinition);
		try {
			 //savetodb or do some operation
			 transactionManager.commit(transactionStatus);
		}catch(Exception e) {
			transactionManager.rollback(transactionStatus);
		}
		
	}
	
	
}
