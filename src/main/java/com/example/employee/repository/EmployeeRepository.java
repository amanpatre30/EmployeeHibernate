package com.example.employee.repository;

import com.example.employee.model.Employee;
import java.util.ArrayList;

public interface EmployeeRepository {
    ArrayList<Employee> getEmployee();
    Employee addEmployee(Employee employee);
    Employee getEmployeeById(int employeeId);
    Employee updateEmployee(int employeeId, Employee employee);
    void deleteEmployee(int employeeId);
}
