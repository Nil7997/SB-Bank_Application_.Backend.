package com.bank.app.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bank.app.entity.Account;
import com.bank.app.exception.InsufficientBalanceException;
import com.bank.app.exception.ResourceNotFoundException;
import com.bank.app.repository.AccountRepository;

@Service
public class AccountServiceImpl implements AccountService 
{
	@Autowired
	private AccountRepository repository;
	
	@Override
	public Account createAccount(Account ac) 
	{
		return repository.save(ac);
	}
	
	@Override
	public Account getAccountById(Long id) 
	{
		return repository.findById(id)
		                .orElseThrow(() -> new ResourceNotFoundException("Account not found with id: " + id));
	}
	
	@Override
	public List<Account> getAllAccounts() 
	{
		List<Account> list = repository.findAll();
		return list;
	}
	
	@Override
	public Account deposit(Long id, Double amount) 
	{
		 Account account = repository.findById(id)
	                .orElseThrow(() -> new ResourceNotFoundException("Account not found with id: " + id));

	        account.setBalance(account.getBalance() + amount);

	        return repository.save(account);
	}
	
	@Override
	public Account withdraw(Long id, Double amount) {
		Account account=repository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Account not found with id : "+id));
		
		  // 👉 Insufficient Balance Check
	    if (account.getBalance() < amount) {
	        throw new InsufficientBalanceException(
	                "Insufficient balance. Available balance is: " + account.getBalance());
	    }
	    
		account.setBalance(account.getBalance()-amount);
		
		return repository.save(account);
	}
	
	@Override
	public String deleteAccount(Long id) {
		  Account account = repository.findById(id)
		            .orElseThrow(() -> 
		                new ResourceNotFoundException("Account not found with id : " + id)
		            );

		    repository.delete(account);
		    
		return "Account deleted successfully";
	}
}
