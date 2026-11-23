package com.example.hrms.repo;
import com.example.hrms.model.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;
public interface AttendanceRepo extends JpaRepository<Attendance,Long> { java.util.Optional<Attendance> findByEmployeeIdAndWorkDate(Long id,java.time.LocalDate date); java.util.List<Attendance> findByEmployeeIdOrderByWorkDateDesc(Long id); }