package com.ems.code.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ems.code.model.Admin;
import com.ems.code.model.Duty;
import com.ems.code.model.Employee;
import com.ems.code.model.Leave;
import com.ems.code.model.Manager;
import com.ems.code.security.JWTUtilizer;
import com.ems.code.service.AdminService;
import com.ems.code.service.DutyService;
import com.ems.code.service.ManagerService;

@RestController
@RequestMapping("/admin")
@CrossOrigin("*")
public class AdminController {
	
	@Autowired
	private AdminService adminService;
	
	@Autowired
	private ManagerService managerService;
	
	@Autowired
	private DutyService dutyService;
	
	@Autowired
	private JWTUtilizer jwtService;
	
	@PostMapping("/addmanager")
	public ResponseEntity<String> addManager(@RequestBody Manager manager, @RequestHeader("Authorization") String authHeader){
		String token = authHeader.substring(7);
		if(!jwtService.validateToken(token).get("role").equals("ADMIN")) {
			return ResponseEntity.status(403).body("Access Denied! Admin privileges required");
		}
		adminService.addManager(manager);
		return ResponseEntity.ok("Manager Added Successfully with ID :" + manager.getId());
	}
	
	@GetMapping("/viewallmanagers")
	public ResponseEntity<List<Manager>> viewAllManagers(@RequestHeader("Authorization") String authHeader){
		String token = authHeader.substring(7);
		if(!jwtService.validateToken(token).get("role").equals("ADMIN")) {
			return ResponseEntity.status(403).body(null);
		}
		return ResponseEntity.ok(adminService.viewAllManagers());
	}
	@GetMapping("/viewallemployees")
	public ResponseEntity<List<Employee>> viewAllEmployees(@RequestHeader("Authorization") String authHeader){
		String token = authHeader.substring(7);
		if(!jwtService.validateToken(token).get("role").equals("ADMIN")) {
			return ResponseEntity.status(403).body(null);
		}
		return ResponseEntity.ok(adminService.viewAllEmployee());
	}
	
	@PutMapping("/assigndutytomanager")
	public ResponseEntity<String> assignDutyToManager(@RequestBody Duty duty, @RequestHeader("Authorization") String authHeader){
		String token = authHeader.substring(7);
		if(!jwtService.validateToken(token).get("role").equals("ADMIN")) {
			return ResponseEntity.status(403).body("Access Denied! Admin privileges required");
		}
		Manager m = new Manager();
		Admin a = new Admin();
	    dutyService.assignDutybyAdminToManager(duty, m.getId(), a.getId());
	    return ResponseEntity.ok("Duty Assigned to Manager Successfully");
	}
	@PutMapping("/assigndutytoemployee")
	public ResponseEntity<String> assignDutyToEmployee(@RequestBody Duty duty, @RequestHeader("Authorization") String authHeader){
		String token = authHeader.substring(7);
		if(!jwtService.validateToken(token).get("role").equals("ADMIN")) {
			return ResponseEntity.status(403).body("Access Denied! Admin privileges required");
		}
		Employee e = new Employee();
		Admin a = new Admin();
	    dutyService.assignDutybyAdminToManager(duty, e.getId(), a.getId());
	    return ResponseEntity.ok("Duty Assigned to Employee Successfully");
	}
	@PutMapping("/updateempaccstatus")
	public ResponseEntity<String> updateEmployeeAccountStatus(@RequestParam Long empid, @RequestParam String status, @RequestHeader("Authorization") String authHeader){
		String token = authHeader.substring(7);
		if(!jwtService.validateToken(token).get("role").equals("ADMIN")) {
			return ResponseEntity.status(403).body("Access Denied! Admin privileges required");
		}
		String message = managerService.updateEmployeeAccountStatus(empid, status.toUpperCase());
		return ResponseEntity.ok(message);
	}
	@GetMapping("/viewallapplications")
	public ResponseEntity<List<Leave>> viewAllLeaveApplicatioons(@RequestHeader("Authorization") String authHeader){
		String token = authHeader.substring(7);
		if(!jwtService.validateToken(token).get("role").equals("ADMIN")) {
			return ResponseEntity.status(403).body(null);
		}
		List<Leave> leaves = adminService.viewAllLeaveApplications();
		return ResponseEntity.ok(leaves);
	}
	@DeleteMapping("/deleteemployee")
	public ResponseEntity<String> deleteEmployee(@RequestParam Long eid, @RequestHeader("Authorization") String authHeader){
		String token = authHeader.substring(7);
		if(!jwtService.validateToken(token).get("role").equals("ADMIN")) {
			return ResponseEntity.status(403).body("Access Denied! Admin privileges required");
		}
		String res = adminService.deleteEmployee(eid);
		return ResponseEntity.ok(res);
	}
	@DeleteMapping("/deletemanager")
	public ResponseEntity<String> deleteManager(@RequestParam Long mid, @RequestHeader("Authorization") String authHeader){
		String token = authHeader.substring(7);
		if(!jwtService.validateToken(token).get("role").equals("ADMIN")) {
			return ResponseEntity.status(403).body("Access Denied! Admin privileges required");
		}
		String res = adminService.deleteEmployee(mid);
		return ResponseEntity.ok(res);
	}
	@GetMapping("/viewemployeeduties")
	public ResponseEntity<List<Duty>> viewEmployeeAssignedDuties(@RequestParam Long eid ,@RequestHeader("Authorization") String authHeader){
		String token = authHeader.substring(7);
		if(!jwtService.validateToken(token).get("role").equals("ADMIN")) {
			return ResponseEntity.status(403).body(null);
		}
		
		List<Duty> duties = dutyService.viewAllDutiesOfEmployee(eid);
		return ResponseEntity.ok(duties);
	}
	@GetMapping("/viewassigneddutiesbymanager")
	public ResponseEntity<List<Duty>> getDutiesAssignedByManager(@RequestParam int id, @RequestHeader("Authorization") String authHeader){
		String token = authHeader.substring(7);
		if(!jwtService.validateToken(token).get("role").equals("ADMIN")) {
			return ResponseEntity.status(403).body(null);
		}
		List<Duty> duties = dutyService.viewDutiesAssignedByAdmin(id);
		return ResponseEntity.ok(duties);
	}
	@GetMapping("/managercount")
	public ResponseEntity<Long> getManagerCount(@RequestHeader("Authorization") String authHeader){
		String token = authHeader.substring(7);
		if(!jwtService.validateToken(token).get("role").equals("ADMIN")) {
			return ResponseEntity.status(403).body(null);
		}
		return ResponseEntity.ok(adminService.managerCount());
	}
	@GetMapping("/employeecount")
	public ResponseEntity<Long> getEmployeeCount(@RequestHeader("Authorization") String authHeader){
		String token = authHeader.substring(7);
		if(!jwtService.validateToken(token).get("role").equals("ADMIN")) {
			return ResponseEntity.status(403).body(null);
		}
		return ResponseEntity.ok(adminService.employeeCount());
	}
	
}
