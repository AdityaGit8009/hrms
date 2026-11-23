package com.example.hrms.repo;
import com.example.hrms.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
public interface EmployeeRepo extends JpaRepository<Employee,Long> { org.springframework.data.domain.Page<Employee> findByFullNameContainingIgnoreCaseOrCodeContainingIgnoreCase(String name,String code,org.springframework.data.domain.Pageable page);
 @org.springframework.data.jpa.repository.Lock(jakarta.persistence.LockModeType.PESSIMISTIC_WRITE)
 @org.springframework.data.jpa.repository.Query("select e from Employee e where e.id = :id") java.util.Optional<Employee> lockById(@org.springframework.data.repository.query.Param("id") Long id); }