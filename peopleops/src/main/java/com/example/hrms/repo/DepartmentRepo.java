package com.example.hrms.repo;
import com.example.hrms.model.Department;
import org.springframework.data.jpa.repository.JpaRepository;
public interface DepartmentRepo extends JpaRepository<Department,Long> {  }