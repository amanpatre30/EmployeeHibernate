package com.example.employee.service;

import com.example.employee.repository.EmployeeRepository;
import com.example.employee.repository.EmployeeJpaRepository;
import com.example.employee.model.Employee;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.*;

// Write your code here
@Service
public class EmployeeJpaService implements EmployeeRepository {

    @Autowired
    private EmployeeJpaRepository employeeJpaRepository;

    @Override
    public ArrayList<Employee> getEmployee() {
        List<Employee> employeeList = employeeJpaRepository.findAll();
        return new ArrayList<>(employeeList);
    }

    @Override
    public Employee addEmployee(Employee employee) {
        employeeJpaRepository.save(employee);
        return employee;
    }

    @Override
    public Employee getEmployeeById(int employeeId) {
        try {
            Employee employee = employeeJpaRepository.findById(employeeId).get();
            return employee;
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }

    @Override
    public Employee updateEmployee(int employeeId, Employee employee) {
        try {
            Employee existEmployee = employeeJpaRepository.findById(employeeId).get();

            if (employee.getEmployeeName() != null) {
                existEmployee.setEmployeeName(employee.getEmployeeName());
            }
            if (employee.getEmail() != null) {
                existEmployee.setEmail(employee.getEmail());
            }
            if (employee.getDepartment() != null) {
                existEmployee.setDepartment(employee.getDepartment());
            }

            employeeJpaRepository.save(existEmployee);
            return existEmployee;
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }

    @Override
    public void deleteEmployee(int employeeId) {
        try {
            employeeJpaRepository.deleteById(employeeId);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
    }
}
