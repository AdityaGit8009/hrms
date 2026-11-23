package com.example.hrms.model;
import jakarta.persistence.*;
@Entity @Table(name="applications")
public class AppliedJob {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Version private long version;
 public Long getId(){return id;}
 public long getVersion(){return version;}
 private Long jobId;
 public Long getJobId(){return jobId;}
 public void setJobId(Long value){this.jobId=value;}
 private String candidateName;
 public String getCandidateName(){return candidateName;}
 public void setCandidateName(String value){this.candidateName=value;}
 private String email;
 public String getEmail(){return email;}
 public void setEmail(String value){this.email=value;}
 private String stage;
 public String getStage(){return stage;}
 public void setStage(String value){this.stage=value;}
 @Column(length=2000) private String notes;
 public String getNotes(){return notes;}
 public void setNotes(String value){this.notes=value;}
}
