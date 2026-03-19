package com.revworkforce.model;

public class Goal {

    private int goalId;
    private int empId;
    private String description;
    private String deadline;
    private String priority;
    private int progress;

    public Goal(int empId, String description,
                String deadline, String priority) {

        this.empId = empId;
        this.description = description;
        this.deadline = deadline;
        this.priority = priority;
        this.progress = 0;
    }

    public int getEmpId() { return empId; }
    public String getDescription() { return description; }
    public String getDeadline() { return deadline; }
    public String getPriority() { return priority; }
}
