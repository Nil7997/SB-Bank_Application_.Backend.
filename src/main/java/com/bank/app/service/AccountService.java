package com.bank.app.service;

import java.util.List;

import com.bank.app.entity.Account;

public interface AccountService {

	Account createAccount(Account ac);

	Account getAccountById(Long id);

	List<Account> getAllAccounts();

	Account deposit(Long id, Double amount);

	Account withdraw(Long id, Double amount);

	String deleteAccount(Long id);

}
