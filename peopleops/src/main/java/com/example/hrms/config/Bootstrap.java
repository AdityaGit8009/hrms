package com.example.hrms.config;
import com.example.hrms.model.Account;
import com.example.hrms.repo.AccountRepo;
import org.springframework.boot.*;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
@Component public class Bootstrap implements ApplicationRunner {
 private final AccountRepo repo;private final PasswordEncoder encoder;private final String password;
 public Bootstrap(AccountRepo r,PasswordEncoder e,@Value("${hrms.bootstrap-password:}") String p){repo=r;encoder=e;password=p;}
 public void run(ApplicationArguments args){if(repo.count()==0){if(password.length()<12||password.length()>64)throw new IllegalStateException("First start requires HRMS_ADMIN_PASSWORD between 12 and 64 characters");var a=new Account();a.setUsername("admin");a.setPasswordHash(encoder.encode(password));a.setRole("ADMIN");a.setEnabled(true);repo.save(a);}}
}