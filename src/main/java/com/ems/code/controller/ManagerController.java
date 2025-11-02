package com.ems.code.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ems.code.model.Duty;
import com.ems.code.model.Employee;
import com.ems.code.model.Leave;
import com.ems.code.security.JWTUtilizer;
import com.ems.code.service.DutyService;
import com.ems.code.service.LeaveService;
import com.ems.code.service.ManagerService;

@RestController
@RequestMapping("/manager")
@CrossOrigin("*")
public class ManagerController {
	
	@Autowired
	private JWTUtilizer jwtService;
	
	@Autowired
	private ManagerService managerService;
	
	@Autowired
	private LeaveService leaveServce;
	
	@Autowired
	private DutyService dutyService;
	
	private boolean isAuthorized(String authHeader, String expectedrole) {
		try {
			String token = authHeader.substring(7);
			String role = jwtService.validateToken(token).get("role");
			
			return role.equals(expectedrole);
		} catch (Exception e) {
			return false;
		}
	}
	
	@GetMapping("/viewallemployees")
	public ResponseEntity<List<Employee>>  viewAllEmployees(@RequestHeader("Authorization") String authHeader){
		if(!isAuthorized(authHeader,"MANAGER")) {
			return ResponseEntity.status(403).body(null);
		}
		
		return ResponseEntity.ok(managerService.viewAllEmployees());
	}
	
	@PutMapping("/updateempaccstatus")
	public ResponseEntity<String> updateEmpAccountStatus(@RequestParam Long empid, @RequestParam String  status,@RequestHeader("Authorization") String authHeader){
		String token = authHeader.substring(7);
		if(!jwtService.validateToken(token).get("role").equals("MANAGER")) {
			return ResponseEntity.status(403).body("Access Denied! Manager Previleges are required");
		}
		String message = managerService.updateEmployeeAccountStatus(empid, status.toUpperCase());
		return ResponseEntity.ok(message);
	}
	
	@PostMapping("/applyleave")
	public ResponseEntity<Leave> applyLeave(@RequestBody Leave leave, @RequestParam Long managerid, @RequestHeader("Authorization") String authHeader){
		if(!isAuthorized(authHeader,"MANAGER")) {
			return ResponseEntity.status(403).body(null);
		}
		Leave l = leaveServce.applyLeaveByManager(leave, managerid);
		return ResponseEntity.ok(l);
	}
	
	@GetMapping("/viewownleaves")
	public ResponseEntity<List<Leave>> viewOwnLeaves(@RequestParam Long managerid, @RequestHeader("Authorization") String authHeader){
		String token = authHeader.substring(7);
		if(!jwtService.validateToken(token).get("role").equals("MANAGER")) {
			return ResponseEntity.status(403).body(null);
		}
		List<Leave> le = leaveServce.viewLeavesByManager(managerid);
		return ResponseEntity.ok(le);
	}
	
	@PutMapping("/updateleavestatus")
	public ResponseEntity<String> updateEmployeeLeaveStatus(@RequestHeader("Authorization") String authHeader, @RequestParam int leaveid, @RequestParam String status){
		String token = authHeader.substring(7);
		if(!jwtService.validateToken(token).get("role").equals("MANAGER")) {
			return ResponseEntity.status(403).body("Access Denied! Manager Previleges are required");
		}
		
		String result = leaveServce.updateLeaveStatus(leaveid, status);
		return ResponseEntity.ok(result);
	}
	
	@PostMapping("/assigndutytoemp")
	public ResponseEntity<String> assignDutyToEmployee(@RequestBody Duty duty, @RequestParam Long managerid, @RequestParam Long empid, @RequestHeader("Authorization") String authHeader){
		String token = authHeader.substring(7);
		if(!jwtService.validateToken(token).get("role").equals("MANAGER")) {
			return ResponseEntity.status(403).body("Access Denied! Manager Previleges are required");
		}
		dutyService.assignDutyByManagerToEmployee(duty, empid, managerid);
		return ResponseEntity.ok("Duty Assigned to Employee Successfully"); 
	}
	
	@GetMapping("/viewassignedduties")
	public ResponseEntity<List<Duty>> viewAssignedDuties(@RequestBody Duty duty, @RequestParam Long managerid, @RequestParam Long empid, @RequestHeader("Authorization") String authHeader){
		String token = authHeader.substring(7);
		if(!jwtService.validateToken(token).get("role").equals("MANAGER")) {
			return ResponseEntity.status(403).body(null);
		}
		List<Duty> le = dutyService.viewDutiesAssignedByManager(managerid);
		return ResponseEntity.ok(le);
		
	}
	
}
