package com.example.hrms.model;
import jakarta.persistence.*;
@Entity @Table(name="employees")
public class Employee {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Version private long version;
 public Long getId(){return id;}
 public long getVersion(){return version;}
 private String code;
 public String getCode(){return code;}
 public void setCode(String value){this.code=value;}
 private String fullName;
 public String getFullName(){return fullName;}
 public void setFullName(String value){this.fullName=value;}
 private String email;
 public String getEmail(){return email;}
 public void setEmail(String value){this.email=value;}
 private String designation;
 public String getDesignation(){return designation;}
 public void setDesignation(String value){this.designation=value;}
 private Long departmentId;
 public Long getDepartmentId(){return departmentId;}
 public void setDepartmentId(Long value){this.departmentId=value;}
 private java.time.LocalDate joinedOn;
 public java.time.LocalDate getJoinedOn(){return joinedOn;}
 public void setJoinedOn(java.time.LocalDate value){this.joinedOn=value;}
 private boolean active;
 public boolean getActive(){return active;}
 public void setActive(boolean value){this.active=value;}
}
