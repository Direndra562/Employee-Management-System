package com.ems.code.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ems.code.model.Admin;
import com.ems.code.model.Duty;
import com.ems.code.model.Employee;
import com.ems.code.model.Manager;
import com.ems.code.repository.AdminRepository;
import com.ems.code.repository.DutyRepository;
import com.ems.code.repository.EmployeeRepository;
import com.ems.code.repository.ManagerRepository;

@Service
public class DutiesServiceImpl implements DutyService{
	
	@Autowired
	private EmployeeRepository employeeRepository;
	
	@Autowired
	private AdminRepository adminRepository;
	
	@Autowired
	private DutyRepository dutyRepository;
	
	@Autowired
	private ManagerRepository managerRepository;
	
	@Override
	public Duty assignDutyAdminToEmployee(Duty duty, Long empid, int adminid) {
		Employee emp = employeeRepository.findById(empid).orElse(null);
		Admin admin = adminRepository.findById(adminid).orElse(null);
		if(emp != null && admin != null) {
			duty.setEmployee(emp);
			duty.setAssignedByAdmin(admin);
			return dutyRepository.save(duty);
		}
		return null;
	}

	@Override
	public Duty assignDutybyAdminToManager(Duty duty, Long managerid, int adminid) {
		Manager manager = managerRepository.findById(managerid).orElse(null);
		Admin admin = adminRepository.findById(adminid).orElse(null);
		if(manager != null && admin != null) {
			duty.setEmployee(null);
			duty.setManager(manager);
			duty.setAssignedByAdmin(admin);
			return dutyRepository.save(duty);
		}
		return null;
	}

	@Override
	public Duty assignDutyByManagerToEmployee(Duty duty, Long empid, Long managerid) {
		Employee emp = employeeRepository.findById(empid).orElse(null);
		Manager manager = managerRepository.findById(managerid).orElse(null);
		if(emp != null && manager != null) {
			duty.setEmployee(emp);
			duty.setAssignedByManager(manager);
			return dutyRepository.save(duty);
		}
		return null;
	}

	@Override
	public List<Duty> viewAllDutiesOfEmployee(Long eid) {
		return dutyRepository.findByEmployeeId(eid);
	}

	@Override
	public List<Duty> viewDutiesAssignedByManager(Long managerid) {
		return dutyRepository.findByAssignedByManager(managerid);
	}

	@Override
	public List<Duty> viewDutiesAssignedByAdmin(int adminid) {
		return dutyRepository.findByAssignedByAdmin(adminid);
	}

}
