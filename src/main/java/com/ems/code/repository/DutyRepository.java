package com.ems.code.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ems.code.model.Duty;
import com.ems.code.model.Employee;

@Repository
public interface DutyRepository extends JpaRepository<Duty, Integer> {
	public List<Duty> findByEmployee(Employee employee);
	public List<Duty> findByEmployeeId(Long id);
	public List<Duty>findByAssignedByManager(Long managerid);
	public List<Duty> findByAssignedByAdmin(int adminid);
}
