package com.example.demo.dao;
import java.util.List;
import com.example.demo.entity.Employee;
public interface EmployeeDAO {
List<Employee> findAll();
Employee findById(long theId);
Employee save(Employee theEmployee);
void deleteById(long theId);
}