package com.ems.code.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ems.code.model.Employee;
import com.ems.code.model.Leave;
import com.ems.code.model.Manager;
import com.ems.code.repository.EmployeeRepository;
import com.ems.code.repository.LeaveRepository;
import com.ems.code.repository.ManagerRepository;

@Service
public class LeaveServiceImpl implements LeaveService{
	
	@Autowired
	public EmployeeRepository employeeRepository;
	
	@Autowired
	public LeaveRepository leaveRepository;
	
	@Autowired
	private ManagerRepository managerRepository;
	
	@Override
	public Leave applyLeaveByEmployee(Leave leave, Long empid) {
		Employee emp = employeeRepository.findById(empid).orElse(null);
		if(emp != null) {
			leave.setEmployee(emp);
			leave.setStatus("Pending");
			return leaveRepository.save(leave);
		}
		return null;
	}

	@Override
	public List<Leave> viewLeavesByEmployee(Long empid) {
		return leaveRepository.findByEmployeeId(empid);
	}
	
	@Override
	public List<Leave> viewLeavesByManager(Long managerid) {
		return leaveRepository.findByManagerId(managerid);
	}

	@Override
	public List<Leave> viewAllPendingLeaves() {
		return leaveRepository.findByStatus("PENDING");
	}

	@Override
	public Leave applyLeaveByManager(Leave leave, Long managerid) {
		Manager manager = managerRepository.findById(managerid).orElse(null);
		if(manager != null) {
			leave.setManager(manager);
			leave.setStatus("Pending");
			return leaveRepository.save(leave);
		}
		return null;
	}

	@Override
	public List<Leave> viewLeavesStatus(Long managerid) {
		return leaveRepository.findByManagerId(managerid);
	}

	@Override
	public String updateLeaveStatus(int leaveid, String status) {
		Leave leave = leaveRepository.findById(leaveid).orElse(null);
		if(leave != null) {
			leave.setStatus(status.toUpperCase());
			return "Leave Status Updated to :" + status;
		}
		return "Leave ID not Found";
	}

}
