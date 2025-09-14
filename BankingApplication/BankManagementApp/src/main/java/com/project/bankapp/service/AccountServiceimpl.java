package com.project.bankapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.project.bankapp.entity.Account;
import com.project.bankapp.repo.AccountRepository;
@Service
public class AccountServiceimpl implements AccountService{
	@Autowired
	AccountRepository repo;
	@Override
	public Account createAccount(Account account) {
		Account account_save=repo.save(account);
		return account_save;
	}

	@Override
	public Account getAccountDetailsByAccountNumber(Long accountNumber) {
		Optional<Account> account=repo.findById(accountNumber);
		if(account.isEmpty()) {
			throw new RuntimeException("Account does not exist");
		}
		Account account_found=account.get();
		return account_found;
	}

	@Override
	public List<Account> getAllAccountDetails() {
		List<Account> listofAccount=repo.findAll();
		return listofAccount;
	}

	@Override
	public Account depositAmount(Long accountNumber, Double amount) {
		Optional<Account> account=repo.findById(accountNumber);
		if(account.isEmpty()) {
			throw new RuntimeException("Account is not present");
		}
		Account accountpresent=account.get();
		Double totalBalance=accountpresent.getAccount_balance()+amount;
		accountpresent.setAccount_balance(totalBalance);
		repo.save(accountpresent);
		return accountpresent;
	}

	@Override
	public Account withdrwaAmount(Long accountNumber, Double amount) {
		Optional<Account> account=repo.findById(accountNumber);
		if(account.isEmpty()) {
			throw new RuntimeException("Account is not present");
		}
		Account accountpresent=account.get();
		Double accountBalance=accountpresent.getAccount_balance()-amount;
		accountpresent.setAccount_balance(accountBalance);
		repo.save(accountpresent);
		return accountpresent;
	}

	@Override
	public void closeAccount(Long accountNumber) {
		getAccountDetailsByAccountNumber(accountNumber);
		repo.deleteById(accountNumber);
		
	}

}
