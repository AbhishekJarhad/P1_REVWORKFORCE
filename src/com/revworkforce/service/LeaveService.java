package com.revworkforce.service;

import java.sql.ResultSet;

import com.revworkforce.dao.LeaveDAO;
import com.revworkforce.dao.NotificationDAO;
import com.revworkforce.enums.LeaveType;

public class LeaveService {

    private LeaveDAO leaveDAO = new LeaveDAO();
    private NotificationDAO notificationDAO = new NotificationDAO();

    // ================= APPLY LEAVE (EMPLOYEE) =================
    public void applyLeave(int empId, LeaveType type) {

        java.sql.Date today = new java.sql.Date(System.currentTimeMillis());

        boolean applied = leaveDAO.applyLeave(
                empId,
                type.name(),
                today,
                today,
                "Personal Reason"
        );

        if (applied) {
            System.out.println("Leave Applied Successfully (Pending Approval)");

            // 🔔 NOTIFY MANAGER
            int managerId = leaveDAO.getManagerIdByEmp(empId);
            notificationDAO.addNotification(
                    managerId,
                    "New leave request from Employee ID: " + empId
            );

        } else {
            System.out.println("Failed to apply leave");
        }
    }


    // ================= VIEW MY LEAVES =================
    public void viewLeaves(int empId) {

        try {
            ResultSet rs = leaveDAO.getLeavesByEmployee(empId);
            boolean found = false;

            while (rs.next()) {
                found = true;
                System.out.println(
                        "Leave ID : " + rs.getInt("leave_id") +
                                " | Type : " + rs.getString("leave_type") +
                                " | From : " + rs.getDate("start_date") +
                                " | To : " + rs.getDate("end_date") +
                                " | Status : " + rs.getString("status")
                );
            }

            if (!found) {
                System.out.println("No leave records found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= VIEW LEAVE BALANCE =================
    public void viewLeaveBalance(int empId) {

        try {
            ResultSet rs = leaveDAO.getLeaveBalance(empId);

            if (rs.next()) {
                System.out.println("---- Leave Balance ----");
                System.out.println("Casual Leave : " + rs.getInt("casual"));
                System.out.println("Sick Leave   : " + rs.getInt("sick"));
                System.out.println("Paid Leave   : " + rs.getInt("paid"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= HOLIDAY CALENDAR =================
    public void viewHolidayCalendar() {

        System.out.println("---- Company Holidays ----");
        System.out.println("01-Jan  : New Year");
        System.out.println("26-Jan  : Republic Day");
        System.out.println("15-Aug  : Independence Day");
        System.out.println("02-Oct  : Gandhi Jayanti");
    }

    // ================= CANCEL LEAVE =================
    public void cancelLeave(int leaveId) {

        boolean cancelled = leaveDAO.cancelLeave(leaveId);

        if (cancelled) {
            System.out.println("Leave cancelled successfully");
        } else {
            System.out.println("Only pending leaves can be cancelled");
        }
    }

    // ================= APPROVE LEAVE (MANAGER) =================
    public void approveLeave(int leaveId) {

        try {
            ResultSet rs = leaveDAO.getLeaveById(leaveId);

            if (rs.next()) {

                int empId = rs.getInt("emp_id");
                String leaveType = rs.getString("leave_type");

                boolean approved = leaveDAO.approveLeave(leaveId);

                if (approved) {
                    // Deduct leave balance
                    leaveDAO.deductLeaveBalance(empId, leaveType, 1);

                    // Send notification
                    notificationDAO.addNotification(
                            empId,
                            "Your leave request (ID: " + leaveId + ") has been approved"
                    );

                    System.out.println("Leave Approved Successfully");
                    System.out.println("Leave balance updated");
                    System.out.println("Notification sent to employee");

                } else {
                    System.out.println("Leave already approved or cancelled");
                }

            } else {
                System.out.println("Leave not found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    // ===== VIEW TEAM LEAVE REQUESTS (MANAGER) =====
    public void viewTeamLeaves(int managerId) {

        try {
            ResultSet rs = leaveDAO.getTeamLeaves(managerId);
            boolean found = false;

            System.out.println("---- Team Leave Requests ----");

            while (rs.next()) {
                found = true;
                System.out.println("Leave ID : " + rs.getInt("leave_id") +
                                " | Emp ID : " + rs.getInt("emp_id") +
                                " | Type : " + rs.getString("leave_type") +
                                " | From : " + rs.getDate("start_date") +
                                " | To : " + rs.getDate("end_date") +
                                " | Status : " + rs.getString("status")
                );
            }

            if (!found) {
                System.out.println("No leave requests from your team");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    // ===== APPROVE / REJECT LEAVE (MANAGER) =====
    public void decideLeave(int leaveId, boolean approve, String comment) {

        String status = approve ? "APPROVED" : "REJECTED";

        boolean updated = leaveDAO.updateLeaveStatus(leaveId, status, comment);

        if (updated) {
            System.out.println("Leave " + status + " successfully");
        } else {
            System.out.println("Leave already processed or not found");
        }
    }
    public void viewTeamLeaveCalendar(int managerId) {

        try {
            ResultSet rs = leaveDAO.getTeamLeaveCalendar(managerId);

            System.out.println("---- Team Leave Calendar ----");

            boolean found = false;
            while (rs != null && rs.next()) {
                found = true;
                System.out.println(
                        rs.getString("name") +
                                " | From: " + rs.getDate("start_date") +
                                " | To: " + rs.getDate("end_date") +
                                " | Status: " + rs.getString("status")
                );
            }

            if (!found) {
                System.out.println("No team leaves found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void viewTeamLeaveBalance(int managerId) {

        try {
            ResultSet rs = leaveDAO.getTeamLeaveBalance(managerId);

            System.out.println("---- Team Leave Balance ----");

            boolean found = false;
            while (rs != null && rs.next()) {
                found = true;
                System.out.println(
                        rs.getInt("emp_id") + " | " +
                                rs.getString("name") +
                                " | CL: " + rs.getInt("casual") +
                                " | SL: " + rs.getInt("sick") +
                                " | PL: " + rs.getInt("paid")
                );
            }

            if (!found) {
                System.out.println("No team members found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }



}
