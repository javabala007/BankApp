package com.bala.bank.service.impl;


import java.util.List;

import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.bala.bank.dto.AccountDto;
import com.bala.bank.entity.Account;
import com.bala.bank.mapper.AccountMapper;
import com.bala.bank.repository.AccountRepository;
import com.bala.bank.service.AccountService;
@Service
public class AccountServiceImpl  implements AccountService{
	
	private AccountRepository accountRepository;
	public AccountServiceImpl(AccountRepository accountRepository) {
		
		this.accountRepository = accountRepository;
	}

	@Override
	public AccountDto createAccount(AccountDto accountdto) {
		 Account account=AccountMapper.mapToAccount(accountdto);
		Account savedAccount =accountRepository.save(account);
		return AccountMapper.mapToAccountDto(savedAccount);
	}

	@Override
	public AccountDto getAccountById(Long id) {
		Account account=accountRepository.findById(id).
				orElseThrow(()-> new RuntimeException("Account Not Found"));
		return AccountMapper.mapToAccountDto(account);
	}

	@Override
	public AccountDto deposit(Long id, double amount) {
		Account account=accountRepository.findById(id).
				orElseThrow(()-> new RuntimeException("Account Not Found"));
		amount=account.getBalance()+amount;
	  account.setBalance(amount);
	 Account saveaccount= accountRepository.save(account);
		return AccountMapper.mapToAccountDto(saveaccount);
	}

	@Override
	public AccountDto withdraw(Long id, double amount) {
		Account account=accountRepository.findById(id).
				orElseThrow(()-> new RuntimeException("Account Not Found"));
		if(account.getBalance()<amount) {
			throw new RuntimeException("Insufficient Fund");
		}
		
			double total=account.getBalance()-amount;
			account.setBalance(total);
		Account savedaccount=	accountRepository.save(account);
		return AccountMapper.mapToAccountDto(savedaccount);
		
		
		
	}

	@Override
	public List<AccountDto> getAllAccounts() {
		List<Account> accounts=accountRepository.findAll();
		
		return accounts.stream().map((account)->AccountMapper.mapToAccountDto(account)).collect(Collectors.toList());
		
		
	}

	@Override
	public void deleteAccountById(Long id) {
		System.out.println("recived id in impl==>"+id);
		accountRepository.findById(id).
				orElseThrow(()-> new RuntimeException("Account Not Found"));
		accountRepository.deleteById(id);
	}

}
