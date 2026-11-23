package com.example.hrms.repo;
import com.example.hrms.model.LeaveRequest;
import org.springframework.data.jpa.repository.JpaRepository;
public interface LeaveRequestRepo extends JpaRepository<LeaveRequest,Long> { java.util.List<LeaveRequest> findByEmployeeIdOrderByStartDateDesc(Long id);
 @org.springframework.data.jpa.repository.Query("select l from LeaveRequest l where l.employeeId=:id and l.status in ('PENDING','APPROVED') and l.startDate<=:end and l.endDate>=:start")
 java.util.List<LeaveRequest> overlaps(@org.springframework.data.repository.query.Param("id") Long id,@org.springframework.data.repository.query.Param("start") java.time.LocalDate start,@org.springframework.data.repository.query.Param("end") java.time.LocalDate end);
 long countByStatus(String status); }