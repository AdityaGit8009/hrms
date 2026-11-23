package com.example.hrms.controller;
import org.springframework.web.bind.annotation.*;import org.springframework.security.core.Authentication;import org.springframework.ui.Model;
@ControllerAdvice public class ViewAdvice {
 @ModelAttribute void common(Authentication a,Model m){m.addAttribute("username",a==null?"Guest":a.getName());m.addAttribute("isAdmin",a!=null&&a.getAuthorities().stream().anyMatch(x->x.getAuthority().equals("ROLE_ADMIN")));m.addAttribute("isStaff",a!=null&&a.getAuthorities().stream().anyMatch(x->x.getAuthority().equals("ROLE_ADMIN")||x.getAuthority().equals("ROLE_HR")));}
}