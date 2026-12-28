package com.example.employee.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.employee.repository.DepartmentRepository;
import com.example.employee.repository.EmployeeRepository;
import com.example.employee.entities.Employee;
import com.example.employee.entities.Department;

@Controller
public class EmployeeController {
	public final EmployeeRepository employeeRepository;
	public final DepartmentRepository departmentRepository;

	public EmployeeController(EmployeeRepository employeeRepository, DepartmentRepository departmentRepository) {
		this.employeeRepository = employeeRepository;
		this.departmentRepository = departmentRepository;
	}

//display add form
	@GetMapping("/add")
	public String addShowForm(Model model) {
		List<Department> departments = departmentRepository.getAllDepartments();
		System.out.println("Departments count :" + departments.size());
		model.addAttribute("departments", departments);
		model.addAttribute("employee", new Employee());
		model.addAttribute("today",java.time.LocalDate.now().toString());
		return "add";
	}

//data add to form to db table
	@PostMapping("/add")
	public String addEmployee(@ModelAttribute("employee") Employee employee) {
		employeeRepository.add(employee);
		return "redirect:/list";
	}

	// display all employee list
	@GetMapping("/list")
	public String displayEmployeeList(Model model) {
		List<Employee> employees = employeeRepository.getAllEmployee();
		model.addAttribute("employees", employees);
		return "list";
	}

	// Display update form
	@GetMapping("/edit/{id}")
	public String showUpdateForm(@PathVariable int id, Model model) {
		Employee employee = employeeRepository.getById(id);
		List<Department> departments = departmentRepository.getAllDepartments();
		model.addAttribute("employee", employee);
		model.addAttribute("departments", departments);
		return "edit";
	}

	@PostMapping("/edit")
	public String update(@ModelAttribute("employee") Employee employee) {

		int result = employeeRepository.updateEmployee(employee);
		System.out.println("Update rows:" + result);
		return "redirect:/list";
	}

	@GetMapping("/delete/{id}")
	public String delete(@PathVariable int id) {

		Employee employee = employeeRepository.getById(id);
		int result = employeeRepository.deleteEmployee(employee);
		System.out.println("Deleted rows: " + result);
		return "redirect:/list";
	}
}
