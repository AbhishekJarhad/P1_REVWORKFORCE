package com.revworkforce.model;

public class PerformanceReview {

    private int reviewId;
    private int empId;
    private int reviewYear;
    private String achievements;
    private String improvements;
    private int selfRating;
    private String managerFeedback;
    private int managerRating;

    public PerformanceReview(int empId, int reviewYear,
                             String achievements,
                             String improvements,
                             int selfRating) {

        this.empId = empId;
        this.reviewYear = reviewYear;
        this.achievements = achievements;
        this.improvements = improvements;
        this.selfRating = selfRating;
    }

    // getters only (simple & clean)
    public int getEmpId() { return empId; }
    public int getReviewYear() { return reviewYear; }
    public String getAchievements() { return achievements; }
    public String getImprovements() { return improvements; }
    public int getSelfRating() { return selfRating; }
}
