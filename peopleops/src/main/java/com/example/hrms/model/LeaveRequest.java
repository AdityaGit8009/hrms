package com.example.hrms.model;
import jakarta.persistence.*;
@Entity @Table(name="leave_requests")
public class LeaveRequest {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Version private long version;
 public Long getId(){return id;}
 public long getVersion(){return version;}
 private Long employeeId;
 public Long getEmployeeId(){return employeeId;}
 public void setEmployeeId(Long value){this.employeeId=value;}
 private java.time.LocalDate startDate;
 public java.time.LocalDate getStartDate(){return startDate;}
 public void setStartDate(java.time.LocalDate value){this.startDate=value;}
 private java.time.LocalDate endDate;
 public java.time.LocalDate getEndDate(){return endDate;}
 public void setEndDate(java.time.LocalDate value){this.endDate=value;}
 private int days;
 public int getDays(){return days;}
 public void setDays(int value){this.days=value;}
 @Column(length=2000) private String reason;
 public String getReason(){return reason;}
 public void setReason(String value){this.reason=value;}
 private String status;
 public String getStatus(){return status;}
 public void setStatus(String value){this.status=value;}
 private String reviewer;
 public String getReviewer(){return reviewer;}
 public void setReviewer(String value){this.reviewer=value;}
 @Column(length=2000) private String reviewNote;
 public String getReviewNote(){return reviewNote;}
 public void setReviewNote(String value){this.reviewNote=value;}
}
