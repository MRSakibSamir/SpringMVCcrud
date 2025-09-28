package com.example.springMVCcrud.controller;

import com.example.springMVCcrud.entity.Employee;
import com.example.springMVCcrud.service.EmployeeService;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/employees")
public class EmployeeController {

	private final EmployeeService service;

	public EmployeeController(EmployeeService service) {
		this.service = service;
	}

	@GetMapping
	public String list(Model model) {
		List<Employee> allEmployee = service.getAllEmployees();
		model.addAttribute("employees", allEmployee);
		return "employee-list";
	}

	@GetMapping("/new")
	public String createForm(Model model) {
		model.addAttribute("employee", new Employee());
		return "employee-form";
	}

	@PostMapping
	public String save(@ModelAttribute("employee") Employee emp, @RequestParam("dobStr") String dobStr) {
		if (dobStr != null && !dobStr.isBlank()) {
			emp.setDob(java.time.LocalDate.parse(dobStr).atStartOfDay(java.time.ZoneId.systemDefault()).toInstant());
		}
		service.save(emp);
		return "redirect:/employees";
	}

//	@GetMapping("/edit/{id}")
//	public String editForm(@PathVariable Long id, Model model) {
//		model.addAttribute("employee", service.getEmployeeById(id));
//		return "employee-form";
//	}
	@GetMapping("/edit/{id}")
	public String editForm(@PathVariable Long id, Model model) {
		Optional<Employee> optionalEmp = service.getEmployeeById(id);
		if (optionalEmp.isPresent()) {
			model.addAttribute("employee", optionalEmp.get());
			return "employee-form";
		} else {
			return "redirect:/employees";
		}
	}

	@GetMapping("/delete/{id}")
	public String delete(@PathVariable Long id) {
		service.deleteEmployee(id);
		return "redirect:/employees";
	}

}
