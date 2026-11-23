package com.example.hrms.model;
import jakarta.persistence.*;
@Entity @Table(name="departments")
public class Department {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Version private long version;
 public Long getId(){return id;}
 public long getVersion(){return version;}
 private String name;
 public String getName(){return name;}
 public void setName(String value){this.name=value;}
}
