package com.example.hrms.controller;
import com.example.hrms.repo.*;import com.example.hrms.service.HrmsService;import com.example.hrms.dto.Forms.*;
import org.springframework.stereotype.Controller;import org.springframework.ui.Model;import org.springframework.web.bind.annotation.*;import org.springframework.data.domain.*;import jakarta.validation.Valid;
@Controller @RequestMapping("/admin") public class AdminController {
 private final EmployeeRepo employees;private final DepartmentRepo departments;private final LeaveRequestRepo leaves;private final JobInfoRepo jobs;private final AppliedJobRepo applications;private final AuditEventRepo audits;private final AttendanceRepo attendance;private final AccountRepo accounts;private final HrmsService service;
 public AdminController(EmployeeRepo e,DepartmentRepo d,LeaveRequestRepo l,JobInfoRepo j,AppliedJobRepo a,AuditEventRepo u,AttendanceRepo t,AccountRepo ac,HrmsService s){employees=e;departments=d;leaves=l;jobs=j;applications=a;audits=u;attendance=t;accounts=ac;service=s;}
 private Pageable page(int p){return PageRequest.of(Math.max(0,Math.min(p,100000)),20,Sort.by("id").descending());}
 @GetMapping("/employees") String employees(@RequestParam(defaultValue="") String q,@RequestParam(defaultValue="0") int page,Model m){m.addAttribute("rows",employees.findByFullNameContainingIgnoreCaseOrCodeContainingIgnoreCase(q,q,page(page)));m.addAttribute("departments",departments.findAll());m.addAttribute("q",q);return "admin/employees";}
 @PostMapping("/employees") String employee(@Valid @ModelAttribute EmployeeForm f){service.employee(f);return "redirect:/admin/employees?success";}
 @GetMapping("/departments") String departments(Model m){m.addAttribute("rows",departments.findAll());return "admin/departments";}
 @PostMapping("/departments") String department(@RequestParam String name){service.department(name);return "redirect:/admin/departments?success";}
 @GetMapping("/leaves") String leaves(@RequestParam(defaultValue="0") int page,Model m){m.addAttribute("rows",leaves.findAll(page(page)));return "admin/leaves";}
 @PostMapping("/leaves/decision") String decide(@Valid @ModelAttribute DecisionForm f){service.decide(f);return "redirect:/admin/leaves?success";}
 @GetMapping("/attendance") String attendance(@RequestParam(defaultValue="0") int page,Model m){m.addAttribute("rows",attendance.findAll(page(page)));return "admin/attendance";}
 @GetMapping("/jobs") String jobs(@RequestParam(defaultValue="0") int page,Model m){m.addAttribute("rows",jobs.findAll(page(page)));return "admin/jobs";}
 @PostMapping("/jobs") String job(@Valid @ModelAttribute JobForm f){service.job(f);return "redirect:/admin/jobs?success";}
 @PostMapping("/jobs/close") String close(@RequestParam Long id,@RequestParam long version){service.closeJob(id,version);return "redirect:/admin/jobs?success";}
 @GetMapping("/applications") String applications(@RequestParam(defaultValue="0") int page,Model m){m.addAttribute("rows",applications.findAll(page(page)));m.addAttribute("jobs",jobs.findAll());return "admin/applications";}
 @PostMapping("/applications") String application(@Valid @ModelAttribute ApplicationForm f){service.application(f);return "redirect:/admin/applications?success";}
 @PostMapping("/applications/stage") String stage(@Valid @ModelAttribute StageForm f){service.stage(f);return "redirect:/admin/applications?success";}
 @GetMapping("/audit") String audit(@RequestParam(defaultValue="0") int page,Model m){m.addAttribute("rows",audits.findAll(page(page)));return "admin/audit";}
 @GetMapping("/accounts") String accounts(@RequestParam(defaultValue="0") int page,Model m){m.addAttribute("rows",accounts.findAll(page(page)));m.addAttribute("employees",employees.findAll());return "admin/accounts";}
 @PostMapping("/accounts") String account(@Valid @ModelAttribute AccountForm f){service.account(f);return "redirect:/admin/accounts?success";}
}