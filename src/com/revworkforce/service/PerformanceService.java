package com.revworkforce.service;

import java.sql.ResultSet;

import com.revworkforce.dao.NotificationDAO;
import com.revworkforce.dao.PerformanceDAO;
import com.revworkforce.model.Goal;
import com.revworkforce.model.PerformanceReview;

public class PerformanceService {

    private PerformanceDAO dao = new PerformanceDAO();
    private NotificationDAO notificationDAO = new NotificationDAO();

    // ================= CREATE REVIEW =================
    public void submitReview(PerformanceReview review) {
        dao.saveReview(review);
        System.out.println("Performance review submitted successfully");
    }

    // ================= ADD GOAL =================
    public void addGoal(Goal goal) {
        dao.addGoal(goal);
        System.out.println("Goal added successfully");
    }

    // ================= VIEW GOALS =================
    public void viewGoals(int empId) {

        try {
            ResultSet rs = dao.getGoals(empId);

            while (rs.next()) {
                System.out.println(
                        "Goal ID : " + rs.getInt("goal_id") +
                                " | Description : " + rs.getString("goal_description") +
                                " | Deadline : " + rs.getDate("deadline") +
                                " | Priority : " + rs.getString("priority") +
                                " | Progress : " + rs.getInt("progress") + "%"
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= UPDATE GOAL =================
    public void updateGoalProgress(int goalId, int progress) {
        dao.updateGoalProgress(goalId, progress);
        System.out.println("Goal progress updated");
    }
    // ================= VIEW MANAGER FEEDBACK =================
    public void viewManagerFeedback(int empId) {

        try {
            ResultSet rs = dao.getFeedbackByEmployee(empId);

            boolean found = false;

            while (rs.next()) {
                found = true;
                System.out.println("Review Year      : " + rs.getInt("review_year"));
                System.out.println("Manager Feedback : " + rs.getString("manager_feedback"));
                System.out.println("Manager Rating   : " + rs.getInt("manager_rating"));
                System.out.println("------------------------------------");
            }

            if (!found) {
                System.out.println("No manager feedback available yet");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= MANAGER FEEDBACK =================
    public void provideFeedback(int reviewId,
                                   int empId,
                                   String feedback,
                                   int rating) {

        dao.addManagerFeedback(reviewId, feedback, rating);

        notificationDAO.addNotification(
                empId, "New performance feedback available. Please check feedback section."
        );


        System.out.println("Feedback submitted and employee notified");
    }
}

