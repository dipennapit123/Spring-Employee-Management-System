package com.bway.springproject.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.bway.springproject.utils.DepartmentExcelView;
import com.bway.springproject.utils.DepartmentPdfView;
import com.bway.springproject.model.Department;
import com.bway.springproject.service.DepartmentService;

import jakarta.servlet.http.HttpSession;

@Controller
public class DepartmentController {
	@Autowired
	private DepartmentService deptService;

	@GetMapping("/department")
	public String getDepartment(Model model, HttpSession session) {
		if (session.getAttribute("activeuser") == null) {
			return "LoginForm";
		}
		model.addAttribute("dModel", new Department());
		return "DepartmentForm";
	}

	@PostMapping("/department")
	public String postDepartment(@ModelAttribute Department dept, Model model) {
		deptService.addDept(dept);
		model.addAttribute("dModel", new Department());
		return "redirect:/department";
	}

	@GetMapping("/departmentlist")
	public String getDepartmentList(Model model) {
		
		model.addAttribute("dList", deptService.getDeptList());
		return "DepartmentListForm";
	}

	@GetMapping("/dept/delete")
	public String delete(@RequestParam("id") int did) {
		deptService.deleteDept(did);
		return "redirect:/departmentlist";
	}

	@GetMapping("/dept/edit")
	public String edit(@RequestParam("id") int id, Model model) {

		model.addAttribute("dModel", deptService.getDept(id));
		return "DepatmentEditForm";

	}

	@PostMapping("/dept/update")
	public String update(@ModelAttribute Department dept) {
		deptService.updateDept(dept);
		return "redirect:/departmentlist";

	}

	@GetMapping("/dept/excel")
	public ModelAndView getExcel() {
		ModelAndView mv = new ModelAndView();
		mv.addObject("dList", deptService.getDeptList());
		mv.setView(new DepartmentExcelView());

		return mv;
	}

	@GetMapping("/dept/pdf")
	public ModelAndView getPdf() {
		ModelAndView mv = new ModelAndView();
		mv.addObject("dList", deptService.getDeptList());
		mv.setView(new DepartmentPdfView());

		return mv;
	}
}
