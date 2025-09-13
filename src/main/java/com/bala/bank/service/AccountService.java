package com.bala.bank.service;

import java.util.List;

import com.bala.bank.dto.AccountDto;

public interface AccountService {
	
	AccountDto createAccount(AccountDto accountdto);
	
	AccountDto getAccountById(Long id);
	
	AccountDto deposit(Long id,double amount);
	
	AccountDto withdraw(Long id,double amount);
	
	List<AccountDto> getAllAccounts();
	
	void deleteAccountById(Long id);

}
