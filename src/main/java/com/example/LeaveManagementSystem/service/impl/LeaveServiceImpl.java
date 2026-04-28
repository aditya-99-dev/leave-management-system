package com.example.LeaveManagementSystem.service.impl;

import com.example.LeaveManagementSystem.entity.Leave;
import com.example.LeaveManagementSystem.service.LeaveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.LeaveManagementSystem.exception.ResourceNotFoundException;
import java.util.List;
import com.example.LeaveManagementSystem.repository.LeaveRepository;
@Service
public class LeaveServiceImpl implements LeaveService {

    @Autowired
    private LeaveRepository leaveRepository;

    @Override
    public Leave applyLeave(Leave leave) {
        leave.setStatus("PENDING");
        return leaveRepository.save(leave);
    }

    @Override
    public Leave getLeaveById(Long id) {
        return leaveRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Leave not found"));
    }

    @Override
    public List<Leave> getAllLeaves() {
        return leaveRepository.findAll();
    }

    @Override
    public Leave updateLeave(Long id, Leave updatedLeave) {
        Leave leave = getLeaveById(id);
        leave.setLeaveType(updatedLeave.getLeaveType());
        leave.setStartDate(updatedLeave.getStartDate());
        leave.setEndDate(updatedLeave.getEndDate());
        return leaveRepository.save(leave);
    }

    @Override
    public void deleteLeave(Long id) {
        leaveRepository.deleteById(id);
    }

    @Override
    public Leave approveLeave(Long id) {
        Leave leave = getLeaveById(id);
        leave.setStatus("APPROVED");
        return leaveRepository.save(leave);
    }

    @Override
    public Leave rejectLeave(Long id) {
        Leave leave = getLeaveById(id);
        leave.setStatus("REJECTED");
        return leaveRepository.save(leave);
    }


}
