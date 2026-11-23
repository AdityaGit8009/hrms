package com.example.hrms.config;
import com.example.hrms.repo.AccountRepo;
import org.springframework.context.annotation.*;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import java.time.*;
@Configuration @EnableMethodSecurity public class SecurityConfig {
 @Bean Clock clock(){return Clock.system(ZoneId.of("Asia/Kolkata"));}
 @Bean PasswordEncoder encoder(){return new BCryptPasswordEncoder(12);}
 @Bean UserDetailsService users(AccountRepo repo){return username -> {
  var a=repo.findByUsername(username).orElseThrow(()->new UsernameNotFoundException("Invalid credentials"));
  return User.withUsername(a.getUsername()).password(a.getPasswordHash()).roles(a.getRole()).disabled(!a.getEnabled()).build();};}
 @Bean SecurityFilterChain security(HttpSecurity http) throws Exception {
  http.authorizeHttpRequests(a->a.requestMatchers("/login","/css/**","/error","/actuator/health").permitAll()
    .requestMatchers("/admin/accounts/**","/admin/audit/**").hasRole("ADMIN")
    .requestMatchers("/admin/**").hasAnyRole("ADMIN","HR").anyRequest().authenticated())
   .formLogin(f->f.loginPage("/login").defaultSuccessUrl("/").permitAll())
   .logout(l->l.logoutSuccessUrl("/login?logout").invalidateHttpSession(true).deleteCookies("JSESSIONID"))
   .headers(h->h.contentSecurityPolicy(c->c.policyDirectives("default-src 'self'; style-src 'self'; img-src 'self' data:; frame-ancestors 'none'; form-action 'self'; base-uri 'self'")));
  return http.build();
 }
}