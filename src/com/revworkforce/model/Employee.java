package com.revworkforce.model;

import com.revworkforce.enums.Role;

public class Employee {

    private int empId;
    private String name;
    private String email;
    private String password;
    private Role role;
    private int managerId;

    // existing field
    private String phone;

    // 🔹 NEW FIELDS FOR ADMIN MODULE
    private String department;
    private String designation;
    private String address;
    private String dob;
    private String joiningDate;
    private double salary;
    private String status;

    // ================= EXISTING CONSTRUCTOR (DO NOT REMOVE) =================
    public Employee(int empId, String name, String email,
                    String password, Role role, int managerId,
                    String phone) {

        this.empId = empId;
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
        this.managerId = managerId;
        this.phone = phone;
    }

    // ================= NEW CONSTRUCTOR (ADMIN USE) =================
    public Employee(int empId, String name, String email,
                    String password, Role role,
                    String department, String designation,
                    int managerId, String phone, String address,
                    String dob, String joiningDate,
                    double salary, String status) {

        this.empId = empId;
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
        this.department = department;
        this.designation = designation;
        this.managerId = managerId;
        this.phone = phone;
        this.address = address;
        this.dob = dob;
        this.joiningDate = joiningDate;
        this.salary = salary;
        this.status = status;
    }

    // ================= GETTERS =================
    public int getEmpId() { return empId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public Role getRole() { return role; }
    public int getManagerId() { return managerId; }
    public String getPhone() { return phone; }

    public String getDepartment() { return department; }
    public String getDesignation() { return designation; }
    public String getAddress() { return address; }
    public String getDob() { return dob; }
    public String getJoiningDate() { return joiningDate; }
    public double getSalary() { return salary; }
    public String getStatus() { return status; }
}
