package com.bala.bank.mapper;

import com.bala.bank.dto.AccountDto;
import com.bala.bank.entity.Account;

public class AccountMapper {
	
	public static Account mapToAccount(AccountDto accountDto) {
		
		Account account=new Account(
				accountDto.getId(),
				accountDto.getAccountHolderName(),
				accountDto.getBalance()
				);
		
		return account;
	}
	
public static AccountDto mapToAccountDto(Account account) {
		
		AccountDto accountdto=new AccountDto(
				account.getId(),
				account.getAccountHolderName(),
				account.getBalance()
		
		);
		
		return accountdto;
	}

}
