package com.ems.code.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ems.code.model.Admin;
import com.ems.code.model.Employee;
import com.ems.code.model.Leave;
import com.ems.code.model.Manager;

@Service
public interface AdminService {
	public Admin checkadminLogin(String username, String Password);
	
	public Manager addManager(Manager manager);
	public List<Manager> viewAllManagers();
	public String deleteManager(Long mid);
	public List<Employee> viewAllEmployee();
	public String deleteEmployee(Long eid);
	public long managerCount();
	public long employeeCount();
	
	public List<Leave> viewAllLeaveApplications();

	
	
	
	
	
}
