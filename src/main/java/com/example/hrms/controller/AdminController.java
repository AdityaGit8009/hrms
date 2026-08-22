package com.example.hrms.controller;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import com.example.hrms.dto.JobInfoDto;
import com.example.hrms.model.AdminInfo;
import com.example.hrms.model.AppliedJob;
import com.example.hrms.model.Enquiry;
import com.example.hrms.model.User;
import com.example.hrms.model.JobInfo;
import com.example.hrms.model.Response;
import com.example.hrms.repo.UserRepo;
import com.example.hrms.repo.AdminInfoRepo;
import com.example.hrms.repo.AppliedJobRepo;
import com.example.hrms.repo.EnquiryRepo;
import com.example.hrms.repo.JobInfoRepo;
import com.example.hrms.repo.ResponseRepo;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

@Controller
public class AdminController {
	@Autowired
	UserRepo urepo;
	@Autowired
	JobInfoRepo jrepo;
	@Autowired
	EnquiryRepo erepo;
	@Autowired
	AdminInfoRepo airepo;
	@Autowired
	ResponseRepo rrepo;
	
	@Autowired
	AppliedJobRepo ajrepo;

	@GetMapping("admin/admindashboard")
	public String showaAdminDashboard(HttpSession session,Model model) {
		if (session.getAttribute("admin") == null) {
			return "redirect:/adminlogin";
		}
		
		model.addAttribute("usercounter", urepo.count());
		model.addAttribute("jobcounter", jrepo.count());
		model.addAttribute("enqcounter", erepo.count());
		model.addAttribute("ajcounter", ajrepo.count());

		model.addAttribute("feedcounter", rrepo.countByResponsetype("feedback"));
		model.addAttribute("compcounter", rrepo.countByResponsetype("complaint"));
		
		return "/admin/admindashboard";
	}

	@GetMapping("admin/jobseeker")
	public String viewUsers(HttpSession session, Model model) {
		if (session.getAttribute("admin") == null) {
			return "redirect:/adminlogin";
		}
		List<User> users = urepo.findAll();
		model.addAttribute("users", users);
		return "admin/jobseeker";

	}

	@GetMapping("/admin/logout")
	public String logout(HttpSession session) {
		if (session.getAttribute("admin") == null) {
			return "redirect:/adminlogin";
		}

		session.invalidate();
		return "redirect:/adminlogin";
	}

	@GetMapping("/admin/postjob")
	public String showPostJob(Model model, HttpSession session) {

		if (session.getAttribute("admin") == null) {
			return "redirect:/adminlogin";
		}

		model.addAttribute("jdto", new JobInfoDto());
		return "admin/postjob";
	}

	@PostMapping("/admin/postjob")
	public String saveJob(@ModelAttribute("jdto") JobInfoDto jdto, HttpSession session, RedirectAttributes attrib) {

		if (session.getAttribute("admin") == null) {
			return "redirect:/adminlogin";
		}

		JobInfo ji = new JobInfo();
		ji.setTitle(jdto.getTitle());
		ji.setDescription(jdto.getDescription());
		ji.setLocation(jdto.getLocation());
		ji.setSalary(jdto.getSalary());
		ji.setJobtype(jdto.getJobtype());
		ji.setLastdate(jdto.getLastdate());
		String posteddate = new Date().toString();
		ji.setPostdate(posteddate);
		jrepo.save(ji);

		attrib.addFlashAttribute("msg", "Job details posted successfully");
		return "redirect:/admin/postjob";
	}

	@GetMapping("/admin/enquiries")
	public String viewEnquiries(HttpSession session, Model model) {
		if (session.getAttribute("admin") == null) {
			return "redirect:/adminlogin";
		}
		List<Enquiry> enq = erepo.findAll();
		model.addAttribute("enq", enq);
		return "admin/enquiries";

	}

	@GetMapping("/admin/viewjobs")
	public String viewjobs(HttpSession session, Model model) {
		if (session.getAttribute("admin") == null) {

			return "redirect:/adminlogin";
		}
		List<JobInfo> jinfo = jrepo.findAll();
		model.addAttribute("jinfo", jinfo);
		return "admin/viewjobs";

	}

	@GetMapping("/admin/changeadminpwd")
	public String changeAdminPassword(HttpSession session) {
		if (session.getAttribute("admin") == null) {
			return "return:/adminlogin";
		}
		return "admin/changeadminpwd";
	}

	@PostMapping("/admin/changeadminpwd")
	public String changeAdminPwd(HttpSession session, HttpServletRequest request, RedirectAttributes attrib) {
		if (session.getAttribute("admin") == null) {
			return "redirect:/adminlogin";
		}
		String oldpassword = request.getParameter("oldpassword");
		String newpassword = request.getParameter("newpassword");
		String confirmpassword = request.getParameter("confirmpassword");
		if (!newpassword.equals(confirmpassword)) {
			attrib.addFlashAttribute("msg", "Newpassword and confirmpassword are not matched");
			return "redirect:/admin/changeadminpwd";

		}
		try {
			AdminInfo admin = (AdminInfo) session.getAttribute("admin");
			if (!admin.getPassword().equals(oldpassword)) {
				attrib.addFlashAttribute("msg", "oldpassword is not matched");
				return "redirect:/admin/changeadminpwd";
			}
			admin.setPassword(newpassword);
			airepo.save(admin);
			return "redirect:/admin/logout";
		} catch (Exception e) {
			attrib.addFlashAttribute("msg", " AdminId is not matched");
			return "redirect:/admin/changeadminpwd";

		}

	}

	@GetMapping("/admin/viewfeedback")
	public String viewFeedback(Model model, HttpSession session) {

		if (session.getAttribute("admin") == null) {
			return "redirect:/adminlogin";
		}
		List<Response> feed = rrepo.findByResponsetype("feedback");
		model.addAttribute("feed", feed);
		return "/admin/viewfeedback";

	}

	@GetMapping("/admin/viewcomplaint")
	public String viewComplaint(Model model, HttpSession session) {

		if (session.getAttribute("admin") == null) {
			return "redirect:/adminlogin";
		}
		List<Response> comp = rrepo.findByResponsetype("complaint");
		model.addAttribute("comp", comp);
		return "/admin/viewcomplaint";

	}

	@GetMapping("/admin/deleteenq")
	public String deleteEnquiry(HttpSession session, @RequestParam int id, RedirectAttributes attrib) {
		if (session.getAttribute("admin") == null) {
			return "redirect:/adminlogin";
		}
		Enquiry e = erepo.findById(id).get();
		erepo.delete(e);
		attrib.addFlashAttribute("msg", "Enquiry is deleted successfully");
		return "redirect:/admin/enquiries";
	}

	@GetMapping("/admin/deletejob")
	public String deletejob(@RequestParam int id, HttpSession session,  RedirectAttributes attrib) {
		if (session.getAttribute("admin") == null) {

			return "redirect:/adminlogin";
		}
		JobInfo ji = jrepo.findById(id).get();
		jrepo.delete(ji);
		attrib.addFlashAttribute("msg", "Posted job is deleted successfully.");
		return "redirect:/admin/viewjobs";

	}
	
	@GetMapping("/admin/deletecomp")
	public String deleteComplaint(@RequestParam int id, HttpSession session, RedirectAttributes attrib) {
		if (session.getAttribute("admin") == null) {

			return "redirect:/adminlogin";
		}
		Response c = rrepo.findById(id).get();
		rrepo.delete(c);
		attrib.addFlashAttribute("msg", "Complaint is deleted successfully.");
		return "redirect:/admin/viewcomplaint";

	}
	
	@GetMapping("/admin/deletefeed")
	public String deleteFeedback(@RequestParam int id, HttpSession session, RedirectAttributes attrib) {
		if (session.getAttribute("admin") == null) {

			return "redirect:/adminlogin";
		}
		Response f = rrepo.findById(id).get();
		rrepo.delete(f);
		attrib.addFlashAttribute("msg", "Feedback is deleted");
		return "redirect:/admin/viewfeedback";

	}
@GetMapping("admin/appliedjobs")
	public String viewAppliedJob(HttpSession session,Model model) {
	if (session.getAttribute("admin") == null) {

		return "redirect:/adminlogin";
	}
	List<AppliedJob> aj=ajrepo.findAll();
	model.addAttribute("aj", aj);
	return "/admin/appliedjobs";
}
	
}