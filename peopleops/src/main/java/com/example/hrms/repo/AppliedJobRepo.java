package com.example.hrms.repo;
import com.example.hrms.model.AppliedJob;
import org.springframework.data.jpa.repository.JpaRepository;
public interface AppliedJobRepo extends JpaRepository<AppliedJob,Long> {  }