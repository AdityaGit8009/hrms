package com.example.hrms.repo;
import com.example.hrms.model.AuditEvent;
import org.springframework.data.jpa.repository.JpaRepository;
public interface AuditEventRepo extends JpaRepository<AuditEvent,Long> {  }