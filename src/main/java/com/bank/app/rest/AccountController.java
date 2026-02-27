package com.bank.app.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bank.app.entity.Account;
import com.bank.app.service.AccountService;

@RestController
@RequestMapping(value = "/api/accounts")
public class AccountController 
{
	@Autowired
	private AccountService acService;
	
	//			Create Account
	@PostMapping()
	public ResponseEntity<Account> createAccount(@RequestBody Account ac)
	{
		Account savedAccount=acService.createAccount(ac);
		return new ResponseEntity<Account>(savedAccount,HttpStatus.CREATED);
	}
	
	 @GetMapping(value = "/{id}")
	    public ResponseEntity<Account> getAccountById(@PathVariable Long id) {
		 Account getacbyid=acService.getAccountById(id); 
		 return ResponseEntity.ok(getacbyid);
	    }

	    @GetMapping
	    public ResponseEntity<List<Account>> getAllAccounts() 
	    {
	    	List<Account> list= acService.getAllAccounts();
	        return ResponseEntity.ok(list);
	    }

	    @PutMapping(value = "/{id}/deposit")
	    public ResponseEntity<Account> deposit(@PathVariable Long id,
	                                           @RequestParam Double amount) 
	    {
	    	Account deposit= acService.deposit(id, amount);
	        return ResponseEntity.ok(deposit);
	    }

	    @PutMapping(value = "/{id}/withdraw")
	    public ResponseEntity<Account> withdraw(@PathVariable Long id,
	                                            @RequestParam Double amount) 
	    {
	    	Account withdraw = acService.withdraw(id, amount);
	        return ResponseEntity.ok(withdraw);
	    }

	    @DeleteMapping(value = "/{id}")
	    public ResponseEntity<String> deleteAccount(@PathVariable Long id) {
	    	String msg=acService.deleteAccount(id);
	        return ResponseEntity.ok(msg);
	    }

}
