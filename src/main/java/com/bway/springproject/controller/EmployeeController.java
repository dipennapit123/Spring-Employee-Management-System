package com.bway.springproject.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.bway.springproject.model.Department;
import com.bway.springproject.model.Employee;
import com.bway.springproject.service.DepartmentService;
import com.bway.springproject.service.EmployeeService;

import jakarta.servlet.http.HttpSession;

@Controller
public class EmployeeController {

	@Autowired
	private EmployeeService empService;

	@Autowired
	private DepartmentService deptService;

	@GetMapping("/employee")
	public String getEmployee(Model model, HttpSession session) {
		if (session.getAttribute("activeuser") == null) {
			return "LoginForm";
		}
		deptService.getDeptList();
		model.addAttribute("dList",new Department() );
		model.addAttribute("eList",new Employee());
		return "EmployeeForm";

	}

	@PostMapping("/employee")
	public String postEmployee(@ModelAttribute Employee emp) {
		empService.addEmp(emp);

		return "redirect:/employee";
	}
	@GetMapping("/employeelist")
	public String getemployeeList(Model model) {

		model.addAttribute("eList", empService.getAllEmp());
		return "EmployeeList";
	}

	@GetMapping("/emp/edit")
	public String editEmployee(@RequestParam("id") int id, Model model) {
		model.addAttribute("eModel", empService.getEmpById(id));

		return "EmployeeEditForm";

	}

	@PostMapping("emp/update")
	public String updateEmployee(@ModelAttribute Employee emp) {
		empService.updateEmp(emp);
		return "redirect:/employeelist";
	}
	
	@GetMapping("/emp/delete")
	public String deleteEmployee(@RequestParam("id")int id) {
		empService.deleteEmp(id);
		return"redirect:/employeelist";
	}

}
