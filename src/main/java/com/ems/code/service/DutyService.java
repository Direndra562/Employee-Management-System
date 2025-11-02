package com.ems.code.service;

import java.util.List;

import com.ems.code.model.Duty;

public interface DutyService {
	public Duty assignDutyAdminToEmployee(Duty duty, Long empid, int adminid);
	public Duty assignDutybyAdminToManager(Duty duty, Long managerid, int adminid);
	public Duty assignDutyByManagerToEmployee(Duty duty, Long empid, Long managerid);
	
	public List<Duty> viewAllDutiesOfEmployee(Long eid);
	public List<Duty> viewDutiesAssignedByManager(Long managerid);
	public List<Duty> viewDutiesAssignedByAdmin(int adminid);
	
	

}
