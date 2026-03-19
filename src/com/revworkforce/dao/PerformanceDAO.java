package com.revworkforce.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.revworkforce.model.PerformanceReview;
import com.revworkforce.model.Goal;
import com.revworkforce.util.DBConnection;

public class PerformanceDAO {

    // ================= SAVE REVIEW =================
    public void saveReview(PerformanceReview review) {

        String sql = "INSERT INTO performance_review " +
                        "(emp_id, review_year, achievements, improvements, self_rating) " +
                        "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, review.getEmpId());
            ps.setInt(2, review.getReviewYear());
            ps.setString(3, review.getAchievements());
            ps.setString(4, review.getImprovements());
            ps.setInt(5, review.getSelfRating());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= ADD GOAL =================
    public void addGoal(Goal goal) {

        String sql =
                "INSERT INTO goals " +
                        "(emp_id, goal_description, deadline, priority, progress, status) " +
                        "VALUES (?, ?, ?, ?, 0, 'IN_PROGRESS')";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, goal.getEmpId());
            ps.setString(2, goal.getDescription());
            ps.setString(3, goal.getDeadline());
            ps.setString(4, goal.getPriority());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= VIEW GOALS =================
    public ResultSet getGoals(int empId) {

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps =
                    con.prepareStatement(
                            "SELECT * FROM goals WHERE emp_id=?");

            ps.setInt(1, empId);
            return ps.executeQuery();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // ================= GET FEEDBACK BY EMPLOYEE =================
    public ResultSet getFeedbackByEmployee(int empId) {

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps =
                    con.prepareStatement(
                            "SELECT review_year, manager_feedback, manager_rating " +
                                    "FROM performance_review " +
                                    "WHERE emp_id=? AND manager_feedback IS NOT NULL");

            ps.setInt(1, empId);
            return ps.executeQuery();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // ================= UPDATE GOAL PROGRESS =================
    public void updateGoalProgress(int goalId, int progress) {

        String sql = "UPDATE goals SET progress=? WHERE goal_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, progress);
            ps.setInt(2, goalId);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= MANAGER FEEDBACK =================
    public void addManagerFeedback(int reviewId,
                                   String feedback,
                                   int rating) {

        String sql =
                "UPDATE performance_review " +
                        "SET manager_feedback=?, manager_rating=? " +
                        "WHERE review_id=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, feedback);
            ps.setInt(2, rating);
            ps.setInt(3, reviewId);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

