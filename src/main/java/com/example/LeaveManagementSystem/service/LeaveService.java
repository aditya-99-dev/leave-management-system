package com.example.LeaveManagementSystem.service;
import com.example.LeaveManagementSystem.entity.Leave;

import java.util.List;

    public interface LeaveService
    {

        Leave applyLeave(Leave leave);

        Leave getLeaveById(Long id);

        List<Leave> getAllLeaves();

        Leave updateLeave(Long id, Leave leave);

        void deleteLeave(Long id);

        Leave approveLeave(Long id);

        Leave rejectLeave(Long id);
    }
