package com.project.NBFC.Controllers;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.project.NBFC.Model.Loan;
import com.project.NBFC.Model.Manager;
import com.project.NBFC.Model.NBFC;
import com.project.NBFC.Model.Users;
import com.project.NBFC.Model.transactions;
import com.project.NBFC.Services.ManagerService;
import com.project.NBFC.Services.NBFCService;
import com.project.NBFC.Services.TransactionService;
import com.project.NBFC.Services.UserService;
import com.project.NBFC.Services.loanService;

@Controller
public class ManagerController {

	@Autowired
	ManagerService ms;
	
	@Autowired
	loanService ls;
	
	@Autowired
	UserService us;
	
	@Autowired
	NBFCService ns;
	
	@Autowired
	TransactionService ts;
	
	@RequestMapping("/managerLogin")
	public String managerLogin() {
		return "managerLogin";
	}
	
	@PostMapping("/manager/checkinfo")
	public String checkManagerLogin(@RequestParam("memail") String memail, @RequestParam("mpass") String mpass, HttpSession s1, ModelMap model) {
		Manager m = ms.checkBoth(memail, mpass);
		if(m == null) {
			return "redirect:/managerLogin";
		}
		s1.setAttribute("manager_email", m.getMemail());
		
		List<Loan> pendingLoans = ls.getAllLoansByStatus("Pending");
		model.addAttribute("loans", pendingLoans);
		
		try {
			List<Loan> pending = ls.getAllLoansByStatus("Pending");
			List<Loan> approve = ls.getAllLoansByStatus("Approved");
			List<Loan> disbursed = ls.getAllLoansByStatus("Disbursed");
			List<Loan> active = ls.getAllLoansByStatus("Active");
			List<Loan> rejected = ls.getAllLoansByStatus("Rejected");
			List<Loan> closed = ls.getAllLoansByStatus("Closed");
			
			ArrayList<Integer> a = new ArrayList<Integer>();
			a.add(pending.size());
			a.add(approve.size());
			a.add(disbursed.size());
			a.add(active.size());
			a.add(rejected.size());
			a.add(closed.size());
			
			ObjectMapper om = new ObjectMapper();
			String json = om.writeValueAsString(a);
			model.addAttribute("count_array", json);
		} catch (Exception e) {
			model.addAttribute("count_array", "[0,0,0,0,0,0]");
		}
		
		model.addAttribute("tab", "admin-loans");
		
		return "Managerdashboard";
	}
	
	@RequestMapping("/Managerdashboard")
	public String managerDashboard(HttpServletRequest request, ModelMap model) {
		HttpSession s1 = request.getSession(false);
		if(s1 == null || s1.getAttribute("manager_email") == null) {
			return "redirect:/managerLogin";
		}
		List<Loan> pendingLoans = ls.getAllLoansByStatus("Pending");
		model.addAttribute("loans", pendingLoans);
		
		try {
			List<Loan> pending = ls.getAllLoansByStatus("Pending");
			List<Loan> approve = ls.getAllLoansByStatus("Approved");
			List<Loan> disbursed = ls.getAllLoansByStatus("Disbursed");
			List<Loan> active = ls.getAllLoansByStatus("Active");
			List<Loan> rejected = ls.getAllLoansByStatus("Rejected");
			List<Loan> closed = ls.getAllLoansByStatus("Closed");
			
			ArrayList<Integer> a = new ArrayList<Integer>();
			a.add(pending.size());
			a.add(approve.size());
			a.add(disbursed.size());
			a.add(active.size());
			a.add(rejected.size());
			a.add(closed.size());
			
			ObjectMapper om = new ObjectMapper();
			String json = om.writeValueAsString(a);
			model.addAttribute("count_array", json);
		} catch (Exception e) {
			model.addAttribute("count_array", "[0,0,0,0,0,0]");
		}
		
		model.addAttribute("tab", "admin-loans");
		return "Managerdashboard";
	}
	@RequestMapping("/manager/Dashboard")
	public String getManagerDashboard(HttpServletRequest request, ModelMap model) {
		HttpSession s1 = request.getSession(false);
		if(s1 == null || s1.getAttribute("manager_email") == null) {
			return "redirect:/managerLogin";
		}
		
		List<Loan> pendingCol = ls.getUpcomingEmi(2);
		model.addAttribute("pending", pendingCol);
		
		NBFC n1 = ns.getbyid(1);
		model.addAttribute("nbfc", n1);
		List<Loan> l1 = ls.getAllLoans();
		model.addAttribute("loans", l1);
		model.addAttribute("tab", "Dashboard");
		return "Managerdashboard";
	}
	
	@RequestMapping("/manager/loans")
	public String getManagerLoans(HttpServletRequest request, ModelMap model) {
		HttpSession s1 = request.getSession(false);
		if(s1 == null || s1.getAttribute("manager_email") == null) {
			return "redirect:/managerLogin";
		}
		List<Loan> pendingLoans = ls.getAllLoansByStatus("Pending");
		model.addAttribute("loans", pendingLoans);
		
		try {
			List<Loan> pending = ls.getAllLoansByStatus("Pending");
			List<Loan> approve = ls.getAllLoansByStatus("Approved");
			List<Loan> disbursed = ls.getAllLoansByStatus("Disbursed");
			List<Loan> active = ls.getAllLoansByStatus("Active");
			List<Loan> rejected = ls.getAllLoansByStatus("Rejected");
			List<Loan> closed = ls.getAllLoansByStatus("Closed");
			
			ArrayList<Integer> a = new ArrayList<Integer>();
			a.add(pending.size());
			a.add(approve.size());
			a.add(disbursed.size());
			a.add(active.size());
			a.add(rejected.size());
			a.add(closed.size());
			
			ObjectMapper om = new ObjectMapper();
			String json = om.writeValueAsString(a);
			model.addAttribute("count_array", json);
		} catch (Exception e) {
			model.addAttribute("count_array", "[0,0,0,0,0,0]");
		}
		
		model.addAttribute("tab", "admin-loans");
		return "Managerdashboard";
	}
	
	@RequestMapping("/manager/users")
	public String getManagerUsers(HttpServletRequest request, ModelMap model) {
		HttpSession s1 = request.getSession(false);
		if(s1 == null || s1.getAttribute("manager_email") == null) {
			return "redirect:/managerLogin";
		}
		List<Users> u1 = us.getallusers();
		model.addAttribute("users", u1);
		model.addAttribute("tab", "Users");
		return "Managerdashboard";
	}
	
	@RequestMapping("/manager/emi-calc")
	public String getManagerEmiCalc(HttpServletRequest request, ModelMap model) {
		HttpSession s1 = request.getSession(false);
		if(s1 == null || s1.getAttribute("manager_email") == null) {
			return "redirect:/managerLogin";
		}
		model.addAttribute("tab", "emi-calc");
		return "Managerdashboard";
	}
	
	@RequestMapping("/manager/funds")
	public String getManagerFunds(HttpServletRequest request, ModelMap model) {
		HttpSession s1 = request.getSession(false);
		if(s1 == null || s1.getAttribute("manager_email") == null) {
			return "redirect:/managerLogin";
		}
		List<transactions> t1 = ts.getallTransaction();
		NBFC n1 = ns.getbyid(1);
		model.addAttribute("transactions", t1);
		model.addAttribute("nbfc", n1);
		model.addAttribute("tab", "fund");
		return "Managerdashboard";
	}
	@GetMapping("/manager/approveLoan/{id}")
	public String approveLoan(@PathVariable("id") int id, HttpServletRequest request) {
		HttpSession s1 = request.getSession(false);
		if(s1 == null || s1.getAttribute("manager_email") == null) {
			return "redirect:/managerLogin";
		}
		Loan loan = ls.getbyid(id);
		if(loan != null) {
			loan.setStatus("Approved");
			ls.saveloandata(loan);
		}
		return "redirect:/Managerdashboard";
	}
	
	@GetMapping("/manager/rejectLoan/{id}")
	public String rejectLoan(@PathVariable("id") int id, HttpServletRequest request) {
		HttpSession s1 = request.getSession(false);
		if(s1 == null || s1.getAttribute("manager_email") == null) {
			return "redirect:/managerLogin";
		}
		Loan loan = ls.getbyid(id);
		if(loan != null) {
			loan.setStatus("Rejected");
			ls.saveloandata(loan);
		}
		return "redirect:/Managerdashboard";
	}
	
	@GetMapping("/manager/single-loans/{id}")
	public String singleLoan(@PathVariable("id") int id, HttpServletRequest request, ModelMap model) {
		HttpSession s1 = request.getSession(false);
		if(s1 == null || s1.getAttribute("manager_email") == null) {
			return "redirect:/managerLogin";
		}
		Loan loan = ls.getbyid(id);
		model.addAttribute("loans", loan);
		model.addAttribute("tab", "single-loans");
		return "Managerdashboard";
	}
	
	@RequestMapping("/manager/logout")
	public String logout(HttpServletRequest request) {
		HttpSession s1 = request.getSession();
		s1.invalidate();
		return "redirect:/managerLogin";
	}

	@RequestMapping("/manager/adduser")
	public String add_user(HttpServletRequest request, ModelMap model) {
		HttpSession s1 = request.getSession(false);
		if(s1 == null || s1.getAttribute("manager_email") == null) {
			return "redirect:/managerLogin";
		}
		model.addAttribute("tab", "AddUser");
		return "Managerdashboard";
	}
	
	@PostMapping("/manager/addAdminUser")
	public String add_admin_user(@org.springframework.web.bind.annotation.ModelAttribute("u1") Users u1, ModelMap model) {
		String password="nbfc@default";
		String cpassword="nbfc@default";
		
		u1.setPassword(password);
		u1.setCpassword(cpassword);
		
		us.savedata(u1);
		
		NBFC n1 = ns.getbyid(1);
		n1.setTotalUsers(n1.getTotalUsers()+1);
		ns.saveNBFCinfo(n1);
		
		model.addAttribute("tab","Users");
		return "redirect:/manager/users";
	}

	@RequestMapping("/manager/newLoan")
	public String newLoan(HttpServletRequest request, ModelMap model) {
		HttpSession s1 = request.getSession(false);
		if(s1 == null || s1.getAttribute("manager_email") == null) {
			return "redirect:/managerLogin";
		}
		model.addAttribute("tab", "New-Loan");
		return "Managerdashboard";
	}
}
