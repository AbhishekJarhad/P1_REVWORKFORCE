package com.revworkforce.service;

import java.sql.ResultSet;

import com.revworkforce.dao.EmployeeDAO;
import com.revworkforce.model.Employee;

public class EmployeeService {

    private EmployeeDAO employeeDAO = new EmployeeDAO();

    // ================= REPORTING MANAGER =================
    public Employee getManager(int managerId) {
        return employeeDAO.getEmployeeById(managerId);
    }

    // ================= UPDATE PROFILE =================
    public boolean updateProfile(int empId,
                                 String phone,
                                 String address,
                                 String emergency) {
        return employeeDAO.updateProfile(empId, phone, address, emergency);
    }

    // ================= ADD NEW EMPLOYEE (ADMIN) =================
    public boolean addEmployee(Employee emp) {
        return employeeDAO.addEmployee(emp);
    }

    // ================= VIEW DIRECT REPORTEES (MANAGER) =================
    public void viewReportees(int managerId) {

        try {
            ResultSet rs = employeeDAO.getReportees(managerId);

            System.out.println("---- My Team ----");
            boolean found = false;

            while (rs.next()) {
                found = true;
                System.out.println(
                        rs.getInt("emp_id") + " | " +
                                rs.getString("name")
                );
            }

            if (!found) {
                System.out.println("No employees reporting to you");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= UPCOMING BIRTHDAYS =================
    public void viewUpcomingBirthdays() {

        try {
            ResultSet rs = employeeDAO.getUpcomingBirthdays();

            System.out.println("---- Upcoming Birthdays ----");
            boolean found = false;

            while (rs.next()) {
                found = true;
                System.out.println(
                        rs.getString("name") +
                                " | DOB : " + rs.getDate("dob")
                );
            }

            if (!found) {
                System.out.println("No birthdays this month");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= WORK ANNIVERSARIES =================
    public void viewWorkAnniversaries() {

        try {
            ResultSet rs = employeeDAO.getWorkAnniversaries();

            System.out.println("---- Work Anniversaries ----");
            boolean found = false;

            while (rs.next()) {
                found = true;
                System.out.println(rs.getString("name") + " | Joining Date : " + rs.getDate("joining_date")
                );
            }

            if (!found) {
                System.out.println("No work anniversaries this month");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= EMPLOYEE DIRECTORY =================
    public void viewEmployeeDirectory() {

        try {
            ResultSet rs = employeeDAO.getEmployeeDirectory();

            System.out.println("---- Employee Directory ----");

            while (rs.next()) {
                System.out.println(
                        rs.getInt("emp_id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getString("department") + " | " +
                                rs.getString("designation")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    // ================= ADMIN : ADD NEW EMPLOYEE =================
    public boolean addEmployee(
            Employee emp,
            String department,
            String designation,
            double salary,
            String address,
            java.sql.Date dob,
            java.sql.Date joiningDate) {

        return employeeDAO.addEmployee(
                emp,
                department,
                designation,
                salary,
                address,
                dob,
                joiningDate
        );
    }
    // ================= ADMIN : UPDATE EMPLOYEE =================
    public boolean updateEmployee(
            int empId,
            String department,
            String designation,
            double salary,
            int managerId,
            String status) {

        return employeeDAO.updateEmployee(
                empId, department, designation, salary, managerId, status);
    }


    // ================= ADMIN : SEARCH EMPLOYEE =================
    public void searchEmployeeById(int empId) {

        try {
            ResultSet rs = employeeDAO.searchById(empId);
            printSearchResult(rs);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void searchEmployeeByName(String name) {

        try {
            ResultSet rs = employeeDAO.searchByName(name);
            printSearchResult(rs);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void searchEmployeeByDepartment(String department) {

        try {
            ResultSet rs = employeeDAO.searchByDepartment(department);
            printSearchResult(rs);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void searchEmployeeByDesignation(String designation) {

        try {
            ResultSet rs = employeeDAO.searchByDesignation(designation);
            printSearchResult(rs);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================= COMMON PRINT METHOD =================
    private void printSearchResult(ResultSet rs) throws Exception {

        boolean found = false;

        while (rs != null && rs.next()) {
            found = true;
            System.out.println(
                    rs.getInt("emp_id") + " | " +
                            rs.getString("name") + " | " +
                            rs.getString("department") + " | " +
                            rs.getString("designation") + " | " +
                            rs.getString("status")
            );
        }

        if (!found) {
            System.out.println("No matching employee found");
        }
    }

}
