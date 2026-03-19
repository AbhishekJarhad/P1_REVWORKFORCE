package com.revworkforce.service;

import com.revworkforce.dao.EmployeeDAO;
import com.revworkforce.model.Employee;

public class AuthService {

    private EmployeeDAO employeeDAO = new EmployeeDAO();

    public Employee login(int empId, String password) {
        return employeeDAO.login(empId, password);
    }

}

