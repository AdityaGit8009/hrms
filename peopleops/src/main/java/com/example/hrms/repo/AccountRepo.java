package com.example.hrms.repo;
import com.example.hrms.model.Account;
import org.springframework.data.jpa.repository.JpaRepository;
public interface AccountRepo extends JpaRepository<Account,Long> { java.util.Optional<Account> findByUsername(String username); }