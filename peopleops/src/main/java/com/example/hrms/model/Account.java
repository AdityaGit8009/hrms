package com.example.hrms.model;
import jakarta.persistence.*;
@Entity @Table(name="accounts")
public class Account {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Version private long version;
 public Long getId(){return id;}
 public long getVersion(){return version;}
 private String username;
 public String getUsername(){return username;}
 public void setUsername(String value){this.username=value;}
 private String passwordHash;
 public String getPasswordHash(){return passwordHash;}
 public void setPasswordHash(String value){this.passwordHash=value;}
 private String role;
 public String getRole(){return role;}
 public void setRole(String value){this.role=value;}
 private Long employeeId;
 public Long getEmployeeId(){return employeeId;}
 public void setEmployeeId(Long value){this.employeeId=value;}
 private boolean enabled;
 public boolean getEnabled(){return enabled;}
 public void setEnabled(boolean value){this.enabled=value;}
}
