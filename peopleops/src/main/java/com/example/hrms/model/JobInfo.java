package com.example.hrms.model;
import jakarta.persistence.*;
@Entity @Table(name="jobs")
public class JobInfo {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Version private long version;
 public Long getId(){return id;}
 public long getVersion(){return version;}
 private String title;
 public String getTitle(){return title;}
 public void setTitle(String value){this.title=value;}
 private String location;
 public String getLocation(){return location;}
 public void setLocation(String value){this.location=value;}
 @Column(length=2000) private String description;
 public String getDescription(){return description;}
 public void setDescription(String value){this.description=value;}
 private java.time.LocalDate closingDate;
 public java.time.LocalDate getClosingDate(){return closingDate;}
 public void setClosingDate(java.time.LocalDate value){this.closingDate=value;}
 private String status;
 public String getStatus(){return status;}
 public void setStatus(String value){this.status=value;}
}
