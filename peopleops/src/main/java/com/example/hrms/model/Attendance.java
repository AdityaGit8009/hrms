package com.example.hrms.model;
import jakarta.persistence.*;
@Entity @Table(name="attendance")
public class Attendance {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Version private long version;
 public Long getId(){return id;}
 public long getVersion(){return version;}
 private Long employeeId;
 public Long getEmployeeId(){return employeeId;}
 public void setEmployeeId(Long value){this.employeeId=value;}
 private java.time.LocalDate workDate;
 public java.time.LocalDate getWorkDate(){return workDate;}
 public void setWorkDate(java.time.LocalDate value){this.workDate=value;}
 private java.time.Instant checkedIn;
 public java.time.Instant getCheckedIn(){return checkedIn;}
 public void setCheckedIn(java.time.Instant value){this.checkedIn=value;}
 private java.time.Instant checkedOut;
 public java.time.Instant getCheckedOut(){return checkedOut;}
 public void setCheckedOut(java.time.Instant value){this.checkedOut=value;}
}
