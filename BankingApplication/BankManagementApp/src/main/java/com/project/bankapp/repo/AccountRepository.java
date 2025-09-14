package com.project.bankapp.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.project.bankapp.entity.Account;

public interface AccountRepository extends JpaRepository<Account, Long> {

}
