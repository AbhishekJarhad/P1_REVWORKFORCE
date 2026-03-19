package com.revworkforce.service;

import java.sql.ResultSet;

import com.revworkforce.dao.NotificationDAO;

public class NotificationService {

    private NotificationDAO dao = new NotificationDAO();

    // ================= VIEW NOTIFICATIONS =================
    public void viewNotifications(int empId) {

        try {
            ResultSet rs = dao.getNotifications(empId);
            boolean found = false;

            while (rs.next()) {
                found = true;

                System.out.println(
                        "ID: " + rs.getInt("notification_id") +
                                " | " + rs.getTimestamp("created_at") +
                                " | " + rs.getString("message")
                );
            }

            if (!found) {
                System.out.println("No notifications");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= MARK NOTIFICATION AS READ =================
    public void markNotificationRead(int notificationId) {
        dao.markAsRead(notificationId);
        System.out.println("Notification marked as read");
    }
}

