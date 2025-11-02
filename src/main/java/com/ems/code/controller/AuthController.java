package com.ems.code.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ems.code.dto.LoginRequest;
import com.ems.code.model.Admin;
import com.ems.code.model.Employee;
import com.ems.code.model.Manager;
import com.ems.code.security.JWTUtilizer;
import com.ems.code.service.AdminService;
import com.ems.code.service.EmployeeService;
import com.ems.code.service.ManagerService;

@RestController
@RequestMapping("/auth/checkapi")
@CrossOrigin("*")
public class AuthController {

	@Autowired
	private AdminService adminService;

	@Autowired
	private ManagerService managerService;

	@Autowired
	private EmployeeService employeeService;

	@Autowired
	private JWTUtilizer jwtService;

	@GetMapping("/")
	public String home() {
		return "Employee Management System Backend Project is Running";
	}

	@PostMapping("/checklogin")
	public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
		String identifier = loginRequest.getIdentifier();
		String password = loginRequest.getPassword();

		Admin admin = adminService.checkadminLogin(identifier, password);
		Manager manager = managerService.checkmanagerlogin(identifier, password);
		Employee employee = employeeService.checkemplogin(identifier, password);

		if (admin != null) {
			String token = jwtService.generateJWTToken(admin.getUsername(), "ADMIN");
			Map<String, Object> res = new HashMap<>();
			res.put("role", "admin");
			res.put("message", "Login Successful");
			res.put("token", token);
			res.put("data", admin);

			return ResponseEntity.ok(res);
		}
		if (manager != null) {
			String token = jwtService.generateJWTToken(manager.getUserName(), "MANAGER");
			Map<String, Object> res = new HashMap<>();
			res.put("role", "manager");
			res.put("message", "Login Successful");
			res.put("token", token);
			res.put("data", manager);

			return ResponseEntity.ok(res);
		}
		if (employee != null) {
			if (employee.getAccountStatus().equalsIgnoreCase("Accepted")) {
				String token = jwtService.generateJWTToken(employee.getUsername(), "MANAGER");
				Map<String, Object> res = new HashMap<>();
				res.put("role", "employee");
				res.put("message", "Login Successful");
				res.put("token", token);
				res.put("data", employee);

				return ResponseEntity.ok(res);
			} else {
				return ResponseEntity.status(401).body(
						Map.of("message", "Account Not Approved yet Please Contact Administrator. Current Status: "
								+ employee.getAccountStatus()));
			}
		}
		return ResponseEntity.status(401).body(Map.of("message", "Invalid Username/Email or Password"));
	}
}
