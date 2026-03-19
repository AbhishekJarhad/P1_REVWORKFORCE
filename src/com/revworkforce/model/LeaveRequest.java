package com.revworkforce.model;

import java.sql.Date;

public class LeaveRequest {

    private int leaveId;
    private int empId;
    private String leaveType;
    private Date startDate;
    private Date endDate;
    private String reason;
    private String status;

    public LeaveRequest(int leaveId, int empId, String leaveType,
                        Date startDate, Date endDate, String reason) {
        this.leaveId = leaveId;
        this.empId = empId;
        this.leaveType = leaveType;
        this.startDate = startDate;
        this.endDate = endDate;
        this.reason = reason;
        this.status = "PENDING";
    }

    public int getLeaveId() {
        return leaveId;
    }

    public int getEmpId() {
        return empId;
    }

    public String getLeaveType() {
        return leaveType;
    }

    public Date getStartDate() {
        return startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public String getReason() {
        return reason;
    }

    public String getStatus() {
        return status;
    }
}
