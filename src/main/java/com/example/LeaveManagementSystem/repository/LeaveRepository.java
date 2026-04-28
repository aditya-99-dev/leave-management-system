package com.example.LeaveManagementSystem.repository;

import com.example.LeaveManagementSystem.entity.Leave;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LeaveRepository extends JpaRepository<Leave,Long> {


}
