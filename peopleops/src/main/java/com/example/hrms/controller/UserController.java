package com.example.hrms.controller;
import com.example.hrms.repo.*;import com.example.hrms.service.HrmsService;import com.example.hrms.dto.Forms.*;
import org.springframework.stereotype.Controller;import org.springframework.ui.Model;import org.springframework.web.bind.annotation.*;import jakarta.validation.Valid;
@Controller @RequestMapping("/user") public class UserController {
 private final HrmsService service;private final LeaveRequestRepo leaves;private final AttendanceRepo attendance;
 public UserController(HrmsService s,LeaveRequestRepo l,AttendanceRepo a){service=s;leaves=l;attendance=a;}
 @GetMapping("/profile") String profile(Model m){m.addAttribute("employee",service.myEmployee());return "user/profile";}
 @GetMapping("/leaves") String leaves(Model m){m.addAttribute("rows",leaves.findByEmployeeIdOrderByStartDateDesc(service.myEmployee().getId()));return "user/leaves";}
 @PostMapping("/leaves") String request(@Valid @ModelAttribute LeaveForm f){service.requestLeave(f);return "redirect:/user/leaves?success";}
 @PostMapping("/leaves/cancel") String cancel(@RequestParam Long id,@RequestParam long version){service.cancel(id,version);return "redirect:/user/leaves?success";}
 @GetMapping("/attendance") String attendance(Model m){m.addAttribute("rows",attendance.findByEmployeeIdOrderByWorkDateDesc(service.myEmployee().getId()));return "user/attendance";}
 @PostMapping("/attendance/in") String in(){service.checkIn();return "redirect:/user/attendance?success";}
 @PostMapping("/attendance/out") String out(){service.checkOut();return "redirect:/user/attendance?success";}
}