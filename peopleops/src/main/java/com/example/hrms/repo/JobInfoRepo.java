package com.example.hrms.repo;
import com.example.hrms.model.JobInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
public interface JobInfoRepo extends JpaRepository<JobInfo,Long> { long countByStatusAndClosingDateGreaterThanEqual(String status, LocalDate day); }