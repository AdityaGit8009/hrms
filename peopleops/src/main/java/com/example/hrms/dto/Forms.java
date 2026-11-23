package com.example.hrms.dto;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
public final class Forms {
 public record EmployeeForm(@NotBlank @Size(max=30) String code,@NotBlank @Size(max=120) String fullName,@NotBlank @Email @Size(max=160) String email,@NotBlank @Size(max=120) String designation,@NotNull Long departmentId,@NotNull @PastOrPresent LocalDate joinedOn){}
 public record AccountForm(@NotNull Long employeeId,@NotBlank @Size(min=3,max=100) @Pattern(regexp="[a-zA-Z0-9._@-]+") String username,@NotBlank @Size(min=12,max=64) String password,@NotBlank @Pattern(regexp="ADMIN|HR|EMPLOYEE") String role){}
 public record LeaveForm(@NotNull LocalDate startDate,@NotNull LocalDate endDate,@NotBlank @Size(max=1000) String reason){}
 public record DecisionForm(@NotNull Long id,@NotNull Long version,@NotBlank @Pattern(regexp="APPROVED|REJECTED") String status,@NotBlank @Size(max=1000) String note){}
 public record JobForm(@NotBlank @Size(max=120) String title,@NotBlank @Size(max=120) String location,@NotBlank @Size(max=2000) String description,@NotNull @FutureOrPresent LocalDate closingDate){}
 public record ApplicationForm(@NotNull Long jobId,@NotBlank @Size(max=120) String candidateName,@NotBlank @Email @Size(max=160) String email,@Size(max=2000) String notes){}
 public record StageForm(@NotNull Long id,@NotNull Long version,@NotBlank @Pattern(regexp="SCREENING|INTERVIEW|OFFER|HIRED|REJECTED") String stage){}
 public record PasswordForm(@NotBlank String currentPassword,@NotBlank @Size(min=12,max=64) String newPassword){}
}