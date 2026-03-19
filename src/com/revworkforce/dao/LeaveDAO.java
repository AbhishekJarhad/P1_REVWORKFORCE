package com.revworkforce.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.revworkforce.util.DBConnection;

public class LeaveDAO {

    // ================= APPLY LEAVE =================
    public boolean applyLeave(int empId,
                              String leaveType,
                              java.sql.Date startDate,
                              java.sql.Date endDate,
                              String reason) {

        String sql = "INSERT INTO leave_request " +
                        "(emp_id, leave_type, start_date, end_date, reason, status, applied_date) " +
                        "VALUES (?, ?, ?, ?, ?, 'PENDING', CURDATE())";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, empId);
            ps.setString(2, leaveType);
            ps.setDate(3, startDate);
            ps.setDate(4, endDate);
            ps.setString(5, reason);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }


    // ================= VIEW EMPLOYEE LEAVES =================
    public ResultSet getLeavesByEmployee(int empId) {

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps =
                    con.prepareStatement(
                            "SELECT * FROM leave_request WHERE emp_id=?");

            ps.setInt(1, empId);
            return ps.executeQuery();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // ================= GET LEAVE BY ID (FOR MANAGER APPROVAL) =================
    public ResultSet getLeaveById(int leaveId) {

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps =
                    con.prepareStatement(
                            "SELECT emp_id, leave_type FROM leave_request WHERE leave_id=?");

            ps.setInt(1, leaveId);
            return ps.executeQuery();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // ================= APPROVE LEAVE =================
    public boolean approveLeave(int leaveId) {

        String sql =
                "UPDATE leave_request SET status='APPROVED' " +
                        "WHERE leave_id=? AND status='PENDING'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, leaveId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ================= CANCEL LEAVE =================
    public boolean cancelLeave(int leaveId) {

        String sql =
                "UPDATE leave_request SET status='CANCELLED' " +
                        "WHERE leave_id=? AND status='PENDING'";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, leaveId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ================= DEDUCT LEAVE BALANCE =================
    public boolean deductLeaveBalance(int empId, String leaveType, int days) {

        String column = "";

        if (leaveType.equalsIgnoreCase("CASUAL")) {
            column = "casual";
        } else if (leaveType.equalsIgnoreCase("SICK")) {
            column = "sick";
        } else if (leaveType.equalsIgnoreCase("PAID")) {
            column = "paid";
        }

        String sql =
                "UPDATE leave_balance SET " + column + " = " + column + " - ? WHERE emp_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, days);
            ps.setInt(2, empId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ================= GET LEAVE BALANCE =================
    public ResultSet getLeaveBalance(int empId) {

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps =
                    con.prepareStatement(
                            "SELECT casual, sick, paid FROM leave_balance WHERE emp_id=?");

            ps.setInt(1, empId);
            return ps.executeQuery();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    // ===== GET TEAM LEAVE REQUESTS =====
    public ResultSet getTeamLeaves(int managerId) {

        String sql =
                "SELECT lr.leave_id, lr.emp_id, lr.leave_type, lr.start_date, lr.end_date, lr.status " +
                        "FROM leave_request lr " +
                        "JOIN employee e ON lr.emp_id = e.emp_id " +
                        "WHERE e.manager_id=?";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, managerId);
            return ps.executeQuery();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    // ===== APPROVE / REJECT LEAVE =====
    public boolean updateLeaveStatus(int leaveId, String status, String comment) {

        String sql =
                "UPDATE leave_request " +
                        "SET status=?, manager_comment=? " +
                        "WHERE leave_id=? AND status='PENDING'";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, status);
            ps.setString(2, comment);
            ps.setInt(3, leaveId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    public int getManagerIdByEmp(int empId) {
        String sql = "SELECT manager_id FROM employee WHERE emp_id=?";
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, empId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("manager_id");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }
    public ResultSet getTeamLeaveCalendar(int managerId) {

        String sql =
                "SELECT e.name, lr.start_date, lr.end_date, lr.status " +
                        "FROM leave_request lr " +
                        "JOIN employee e ON lr.emp_id = e.emp_id " +
                        "WHERE e.manager_id = ?";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, managerId);
            return ps.executeQuery();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    public ResultSet getTeamLeaveBalance(int managerId) {

        String sql =
                "SELECT e.emp_id, e.name, lb.casual, lb.sick, lb.paid " +
                        "FROM leave_balance lb " +
                        "JOIN employee e ON lb.emp_id = e.emp_id " +
                        "WHERE e.manager_id = ?";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, managerId);
            return ps.executeQuery();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }


}
