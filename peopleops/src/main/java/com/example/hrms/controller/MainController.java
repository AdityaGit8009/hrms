package com.example.hrms.controller;
import java.time.Clock;
import java.time.LocalDate;
import com.example.hrms.repo.*;import com.example.hrms.service.HrmsService;import com.example.hrms.dto.Forms.*;
import org.springframework.stereotype.Controller;import org.springframework.ui.Model;import org.springframework.web.bind.annotation.*;import jakarta.validation.Valid;
@Controller public class MainController {
 private final EmployeeRepo employees;private final DepartmentRepo departments;private final LeaveRequestRepo leaves;private final JobInfoRepo jobs;private final HrmsService service;private final Clock clock;
 public MainController(EmployeeRepo e,DepartmentRepo d,LeaveRequestRepo l,JobInfoRepo j,HrmsService s,Clock clock){this.clock=clock;employees=e;departments=d;leaves=l;jobs=j;service=s;}
 @GetMapping("/login") String login(){return "login";}
 @GetMapping("/") String dashboard(Model m){m.addAttribute("employees",employees.count());m.addAttribute("departments",departments.count());m.addAttribute("pending",leaves.countByStatus("PENDING"));m.addAttribute("openJobs",jobs.countByStatusAndClosingDateGreaterThanEqual("OPEN",LocalDate.now(clock)));return "index";}
 @GetMapping("/password") String password(){return "user/password";}
 @PostMapping("/password") String password(@Valid @ModelAttribute PasswordForm f){service.password(f);return "redirect:/password?success";}
}