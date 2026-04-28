package com.example.LeaveManagementSystem.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@AllArgsConstructor


@Entity
@Getter
@Setter
@Table(name = "leaves")
public class Leave {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String employeeName;
    private String leaveType;
    private String status;

    private LocalDate startDate;
    private LocalDate endDate;
    public Leave() {
    }
//    // Getters & Setters
//    public Long getId() { return id; }
//
//    public String getEmployeeName() { return employeeName; }
//    public void setEmployeeName(String employeeName) { this.employeeName = employeeName; }
//
//    public String getLeaveType() { return leaveType; }
//    public void setLeaveType(String leaveType) { this.leaveType = leaveType; }
//
//    public String getStatus() { return status; }
//    public void setStatus(String status) { this.status = status; }
//
//    public LocalDate getStartDate() { return startDate; }
//    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
//
//    public LocalDate getEndDate() { return endDate; }
//    public void setEndDate(LocalDate endDate) { this.endDate = endDate;
}
