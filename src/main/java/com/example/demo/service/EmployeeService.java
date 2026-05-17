package com.example.demo.service;

import java.util.List;
import com.example.demo.entity.Employee;
import com.example.demo.request.EmployeeRequest;

public interface EmployeeService {

List<Employee> findAll();
Employee findById(long theId);
Employee save(EmployeeRequest theEmployeeRequest);
Employee update(long id, EmployeeRequest employeeRequest);
Employee convertToEmployee(long id, EmployeeRequest employeeRequest);
void deleteById(long theId);
}
