package com.ems.code.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ems.code.model.Leave;

@Repository
public interface LeaveRepository extends JpaRepository<Leave, Integer>{
	public List<Leave> findByEmployeeId(Long eid);
	public List<Leave> findByStatus(String status);
	public List<Leave> findByManagerId(Long mid);
}
