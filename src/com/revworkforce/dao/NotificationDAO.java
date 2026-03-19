package com.revworkforce.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.revworkforce.util.DBConnection;

public class NotificationDAO {

    // ================= ADD NOTIFICATION =================
    public void addNotification(int empId, String message) {

        String sql = "INSERT INTO notification (emp_id, message) VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ps.setString(2, message);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= GET ALL NOTIFICATIONS =================
    public ResultSet getNotifications(int empId) {

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps =
                    con.prepareStatement(
                            "SELECT notification_id, message, is_read, created_at " +
                                    "FROM notification WHERE emp_id=? ORDER BY created_at DESC");

            ps.setInt(1, empId);
            return ps.executeQuery();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // ================= MARK AS READ =================
    public void markAsRead(int notificationId) {

        String sql = "UPDATE notification SET is_read=TRUE WHERE notification_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, notificationId);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
