package com.example.hrms;

import com.example.hrms.dto.Forms.*;
import com.example.hrms.model.*;
import com.example.hrms.repo.*;
import com.example.hrms.service.HrmsService;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.transaction.annotation.Transactional;
import java.time.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.*;

@SpringBootTest(properties={"spring.profiles.active=test","spring.datasource.url=jdbc:h2:mem:test;MODE=MySQL;DATABASE_TO_LOWER=TRUE;DB_CLOSE_DELAY=-1","spring.datasource.username=sa","spring.datasource.password=","hrms.bootstrap-password=TestBootstrap-Only-123!"})
@AutoConfigureMockMvc @Transactional
class HrmsApplicationTests {
 @Autowired MockMvc mvc; @Autowired HrmsService service; @Autowired EmployeeRepo employees;
 @Autowired AccountRepo accounts; @Autowired DepartmentRepo departments; @Autowired LeaveRequestRepo leaves;
 @Autowired AttendanceRepo attendance; @Autowired JobInfoRepo jobs; @Autowired AppliedJobRepo applications;
 @Autowired AuditEventRepo audits; @Autowired PasswordEncoder encoder;
 Employee employee;
 void as(String name,String role){SecurityContextHolder.getContext().setAuthentication(new UsernamePasswordAuthenticationToken(name,"",AuthorityUtils.createAuthorityList("ROLE_"+role)));}
 @BeforeEach void seed(){as("admin","ADMIN");service.department("Engineering");employee=service.employee(new EmployeeForm("EMP001","Asha Mehra","asha@example.test","Engineer",departments.findAll().get(0).getId(),LocalDate.now().minusDays(10)));service.account(new AccountForm(employee.getId(),"asha","Employee-Only-123!","EMPLOYEE"));}
 LocalDate monday(){return LocalDate.now(ZoneId.of("Asia/Kolkata")).plusWeeks(1).with(java.time.temporal.TemporalAdjusters.nextOrSame(DayOfWeek.MONDAY));}
 @Test void anonymousIsRedirected() throws Exception {SecurityContextHolder.clearContext();mvc.perform(get("/admin/employees")).andExpect(status().is3xxRedirection());}
 @Test void csrfRequired() throws Exception {mvc.perform(post("/admin/departments").with(user("admin").roles("ADMIN")).param("name","Finance")).andExpect(status().isForbidden());}
 @Test void employeeCannotReadAdminRoutes() throws Exception {mvc.perform(get("/admin/employees").with(user("asha").roles("EMPLOYEE"))).andExpect(status().isForbidden());}
 @Test void hrCannotProvisionPrivilegedAccounts() throws Exception {mvc.perform(post("/admin/accounts").with(user("hr").roles("HR")).with(csrf())).andExpect(status().isForbidden());}
 @Test void allAdministrativeTemplatesRender() throws Exception {for(String path:new String[]{"/","/admin/employees","/admin/departments","/admin/accounts","/admin/leaves","/admin/attendance","/admin/jobs","/admin/applications","/admin/audit","/password"})mvc.perform(get(path).with(user("admin").roles("ADMIN"))).andExpect(status().isOk());}
 @Test void allEmployeeTemplatesRender() throws Exception {for(String path:new String[]{"/user/profile","/user/leaves","/user/attendance"})mvc.perform(get(path).with(user("asha").roles("EMPLOYEE"))).andExpect(status().isOk());}
 @Test void formValidationRejectsBadEmployee() throws Exception {mvc.perform(post("/admin/employees").with(user("admin").roles("ADMIN")).with(csrf()).param("code","").param("fullName","Bad").param("email","invalid").param("designation","Engineer").param("departmentId",departments.findAll().get(0).getId().toString()).param("joinedOn","2020-01-01")).andExpect(status().isBadRequest());}
 @Test void passwordsAreHashedAndLoginWorks() throws Exception {var a=accounts.findByUsername("asha").orElseThrow();assertNotEquals("Employee-Only-123!",a.getPasswordHash());assertTrue(encoder.matches("Employee-Only-123!",a.getPasswordHash()));SecurityContextHolder.clearContext();mvc.perform(post("/login").with(csrf()).param("username","asha").param("password","Employee-Only-123!")).andExpect(status().is3xxRedirection()).andExpect(redirectedUrl("/"));}
 @Test void overlapIsRejectedAndDecisionAudited(){as("asha","EMPLOYEE");var l=service.requestLeave(new LeaveForm(monday(),monday().plusDays(2),"Family time"));assertThrows(IllegalArgumentException.class,()->service.requestLeave(new LeaveForm(monday(),monday(),"Overlap")));as("admin","ADMIN");service.decide(new DecisionForm(l.getId(),l.getVersion(),"APPROVED","Coverage confirmed"));assertEquals("APPROVED",leaves.findById(l.getId()).orElseThrow().getStatus());assertTrue(audits.findAll().stream().anyMatch(x->x.getAction().equals("APPROVED")));}
 @Test void selfApprovalIsRejected(){as("asha","HR");var l=service.requestLeave(new LeaveForm(monday(),monday(),"Time off"));assertThrows(IllegalArgumentException.class,()->service.decide(new DecisionForm(l.getId(),l.getVersion(),"APPROVED","Self")));}
 @Test void annualLimitAndWeekendAreEnforced(){as("asha","EMPLOYEE");assertThrows(IllegalArgumentException.class,()->service.requestLeave(new LeaveForm(monday(),monday().plusDays(40),"Too long")));assertThrows(IllegalArgumentException.class,()->service.requestLeave(new LeaveForm(monday().plusDays(5),monday().plusDays(6),"Weekend")));}
 @Test void attendanceCannotBeDuplicated(){as("asha","EMPLOYEE");service.checkIn();assertThrows(IllegalArgumentException.class,()->service.checkIn());service.checkOut();assertThrows(IllegalArgumentException.class,()->service.checkOut());assertEquals(1,attendance.count());}
 @Test void recruitmentRejectsSkippingStages(){service.job(new JobForm("Backend engineer","Lucknow","Java and Spring",LocalDate.now().plusMonths(1)));var j=jobs.findAll().get(0);service.application(new ApplicationForm(j.getId(),"Ravi","ravi@example.test","Referral"));var a=applications.findAll().get(0);assertThrows(IllegalArgumentException.class,()->service.stage(new StageForm(a.getId(),a.getVersion(),"HIRED")));service.stage(new StageForm(a.getId(),a.getVersion(),"INTERVIEW"));assertEquals("INTERVIEW",a.getStage());}
 @Test void staleVersionCannotDecide(){as("asha","EMPLOYEE");var l=service.requestLeave(new LeaveForm(monday(),monday(),"Family"));as("admin","ADMIN");assertThrows(IllegalArgumentException.class,()->service.decide(new DecisionForm(l.getId(),99L,"APPROVED","Stale")));}
 @Test void missingDecisionStatusIsValidationError() throws Exception {mvc.perform(post("/admin/leaves/decision").with(user("admin").roles("ADMIN")).with(csrf()).param("id","1").param("version","0").param("note","Missing status")).andExpect(status().isBadRequest());}
}
