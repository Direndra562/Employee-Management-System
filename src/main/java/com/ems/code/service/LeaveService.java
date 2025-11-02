package com.ems.code.service;

import java.util.List;

import com.ems.code.model.Leave;

public interface LeaveService {
	public Leave applyLeaveByEmployee(Leave leave, Long empid);
	public Leave applyLeaveByManager(Leave leave, Long managerid);
	public List<Leave> viewLeavesStatus(Long managerid);
	public List<Leave> viewLeavesByEmployee(Long empid);
	public List<Leave> viewLeavesByManager(Long managerid);
	public List<Leave> viewAllPendingLeaves();
	public String updateLeaveStatus(int leaveid, String status);
}
