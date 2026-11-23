package com.example.hrms.model;
import jakarta.persistence.*;
@Entity @Table(name="audit_events")
public class AuditEvent {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Version private long version;
 public Long getId(){return id;}
 public long getVersion(){return version;}
 private java.time.Instant occurredAt;
 public java.time.Instant getOccurredAt(){return occurredAt;}
 public void setOccurredAt(java.time.Instant value){this.occurredAt=value;}
 private String actor;
 public String getActor(){return actor;}
 public void setActor(String value){this.actor=value;}
 private String action;
 public String getAction(){return action;}
 public void setAction(String value){this.action=value;}
 private String entityType;
 public String getEntityType(){return entityType;}
 public void setEntityType(String value){this.entityType=value;}
 private Long entityId;
 public Long getEntityId(){return entityId;}
 public void setEntityId(Long value){this.entityId=value;}
 @Column(length=2000) private String detail;
 public String getDetail(){return detail;}
 public void setDetail(String value){this.detail=value;}
}
