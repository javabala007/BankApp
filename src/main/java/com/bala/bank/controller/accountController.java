package com.bala.bank.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bala.bank.dto.AccountDto;
import com.bala.bank.mapper.AccountMapper;
import com.bala.bank.service.AccountService;

import jakarta.websocket.server.PathParam;
@RestController
@RequestMapping("/api/accounts")
public class accountController {
	
	//from mas
	//from master branch
	
	private AccountService accountService;
	
	public accountController(AccountService accountService) {
		
		this.accountService = accountService;
	}
    @PostMapping
	public ResponseEntity<AccountDto> addAccount(@RequestBody AccountDto accountdto){
		return new ResponseEntity<>(accountService.createAccount(accountdto),HttpStatus.CREATED);
	}
	@GetMapping("/{id}")
	public ResponseEntity<AccountDto> getAccountById(@PathVariable Long id){
		AccountDto accountdto=accountService.getAccountById(id);
		return ResponseEntity.ok(accountdto);
	}
	@PutMapping("/deposit/{id}")
	public ResponseEntity<AccountDto> depositAmount(@PathVariable Long id,@RequestBody Map<String,Double> request){
		
		double amount=request.get("amount");
		AccountDto Accountdto=	accountService.deposit(id, amount);
		
		return ResponseEntity.ok(Accountdto);
		
		
	}
	
	@PutMapping("/withdraw/{id}")
	public ResponseEntity<AccountDto> withdrawAmount(@PathVariable Long id,@RequestBody Map<String,Double> request){
		
		double amount=request.get("amount");
		AccountDto Accountdto=	accountService.withdraw(id, amount);
		
		return ResponseEntity.ok(Accountdto);
		
		
	}
	@GetMapping
	public ResponseEntity<List<AccountDto>> getallaccounts(){
	List<AccountDto> Accountdto=	accountService.getAllAccounts();
	return ResponseEntity.ok(Accountdto);
	}
	@DeleteMapping("/{id}")
	public ResponseEntity<String> deleteaccount(@PathVariable Long id){
		System.out.println("recived id in controller==>"+id);
		accountService.deleteAccountById(id);
		
	return ResponseEntity.ok("Successfully Deleted");
	}

}
