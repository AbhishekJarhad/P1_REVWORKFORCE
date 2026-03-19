package com.revworkforce.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.revworkforce.enums.Role;
import com.revworkforce.model.Employee;
import com.revworkforce.util.DBConnection;

public class EmployeeDAO {

    // Login employee using database
    public Employee login(int empId, String password) {

        Employee employee = null;
        String query = "SELECT * FROM employee WHERE emp_id=? AND password=?";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, empId);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                employee = new Employee(
                        rs.getInt("emp_id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("password"),
                        Role.valueOf(rs.getString("role")),
                        rs.getInt("manager_id"),
                        rs.getString("phone")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return employee;
    }

    // Get employee details by employee id
    public Employee getEmployeeById(int empId) {

        Employee employee = null;
        String query = "SELECT * FROM employee WHERE emp_id=?";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, empId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                employee = new Employee(
                        rs.getInt("emp_id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("password"),
                        Role.valueOf(rs.getString("role")),
                        rs.getInt("manager_id"),
                        rs.getString("phone")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return employee;
    }

    // Update employee profile
    public boolean updateProfile(int empId, String phone,String address, String emergencyContact) {

        String query =
                "UPDATE employee SET phone=?, address=?, emergency_contact=? WHERE emp_id=?";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, phone);
            ps.setString(2, address);
            ps.setString(3, emergencyContact);
            ps.setInt(4, empId);

            int rows = ps.executeUpdate();
            return rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }
    // ================= UPCOMING BIRTHDAYS =================
    public ResultSet getUpcomingBirthdays() {

        String sql =
                "SELECT name, dob FROM employee " +
                        "WHERE MONTH(dob) = MONTH(CURDATE())";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            return ps.executeQuery();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // ================= WORK ANNIVERSARIES =================
    public ResultSet getWorkAnniversaries() {

        String sql = "SELECT name, joining_date FROM employee " + "WHERE MONTH(joining_date) = MONTH(CURDATE())";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            return ps.executeQuery();
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
        return null;
    }

    // ================= EMPLOYEE DIRECTORY =================
    public ResultSet getEmployeeDirectory() {

        String sql = "SELECT emp_id, name, department, designation FROM employee";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            return ps.executeQuery();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
    // ===== DIRECT REPORTEES =====
    public ResultSet getReportees(int managerId) {
        String sql = "SELECT emp_id, name FROM employee WHERE manager_id=?";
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
    public boolean addEmployee(Employee emp) {

        String sql = "INSERT INTO employee " + "(emp_id, name, email, password, role, department, designation, " +
                        "manager_id, phone, address, dob, joining_date, salary, status) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, emp.getEmpId());
            ps.setString(2, emp.getName());
            ps.setString(3, emp.getEmail());
            ps.setString(4, emp.getPassword());
            ps.setString(5, emp.getRole().name());
            ps.setString(6, emp.getDepartment());
            ps.setString(7, emp.getDesignation());
            ps.setInt(8, emp.getManagerId());
            ps.setString(9, emp.getPhone());
            ps.setString(10, emp.getAddress());
            ps.setDate(11, java.sql.Date.valueOf(emp.getDob()));
            ps.setDate(12, java.sql.Date.valueOf(emp.getJoiningDate()));
            ps.setDouble(13, emp.getSalary());
            ps.setString(14, emp.getStatus());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ================= ADMIN : ADD NEW EMPLOYEE =================
    public boolean addEmployee(Employee emp,
                               String department,
                               String designation,
                               double salary,
                               String address,
                               java.sql.Date dob,
                               java.sql.Date joiningDate) {

        String sql = "INSERT INTO employee " +
                "(emp_id, name, email, password, role, department, designation, " +
                "manager_id, phone, address, dob, joining_date, status, salary) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, 'ACTIVE', ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, emp.getEmpId());
            ps.setString(2, emp.getName());
            ps.setString(3, emp.getEmail());
            ps.setString(4, emp.getPassword());
            ps.setString(5, emp.getRole().name());
            ps.setString(6, department);
            ps.setString(7, designation);
            ps.setInt(8, emp.getManagerId());
            ps.setString(9, emp.getPhone());
            ps.setString(10, address);
            ps.setDate(11, dob);
            ps.setDate(12, joiningDate);
            ps.setDouble(13, salary);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    // ================= ADMIN : UPDATE EMPLOYEE =================
    public boolean updateEmployee(
            int empId,
            String department,
            String designation,
            double salary,
            int managerId,
            String status) {

        String sql = """
        UPDATE employee
        SET department = ?,
            designation = ?,
            salary = ?,
            manager_id = ?,
            status = ?
        WHERE emp_id = ?
    """;

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, department);
            ps.setString(2, designation);
            ps.setDouble(3, salary);
            ps.setInt(4, managerId);
            ps.setString(5, status);
            ps.setInt(6, empId);

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    // ================= ADMIN : SEARCH BY ID =================
    public ResultSet searchById(int empId) {

        String sql = "SELECT * FROM employee WHERE emp_id = ?";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, empId);
            return ps.executeQuery();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // ================= ADMIN : SEARCH BY NAME =================
    public ResultSet searchByName(String name) {

        String sql = "SELECT * FROM employee WHERE name LIKE ?";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, "%" + name + "%");
            return ps.executeQuery();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // ================= ADMIN : SEARCH BY DEPARTMENT =================
    public ResultSet searchByDepartment(String department) {

        String sql = "SELECT * FROM employee WHERE department = ?";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, department);
            return ps.executeQuery();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // ================= ADMIN : SEARCH BY DESIGNATION =================
    public ResultSet searchByDesignation(String designation) {

        String sql = "SELECT * FROM employee WHERE designation = ?";

        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, designation);
            return ps.executeQuery();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

}
