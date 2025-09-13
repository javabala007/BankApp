package com.bala.bank.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bala.bank.entity.Account;

//import entity.Account;

public interface AccountRepository extends JpaRepository<Account, Long>{

}
