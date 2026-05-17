package com.example.demo.service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.demo.dao.EmployeeDAO;
import com.example.demo.entity.Employee;
import com.example.demo.request.EmployeeRequest;
@Service
public class EmployeeServiceImpl implements EmployeeService{
private EmployeeDAO employeeDAO;
@Autowired
public EmployeeServiceImpl(EmployeeDAO theEmployeeDAO) {
employeeDAO = theEmployeeDAO;
}
@Override
public List<Employee> findAll(){
return employeeDAO.findAll();
}
@Override
public Employee findById(long theId) {
Employee theEmployee = employeeDAO.findById(theId);
return theEmployee;
}
@Transactional
@Override
public Employee save(EmployeeRequest employeeRequest) {
Employee theEmployee = convertToEmployee(0, employeeRequest);
return employeeDAO.save(theEmployee);
}
@Transactional
@Override
public Employee update(long id, EmployeeRequest employeeRequest) {
Employee theEmployee = convertToEmployee(id, employeeRequest);
return employeeDAO.save(theEmployee);
}
@Override
public Employee convertToEmployee(long id, EmployeeRequest employeeRequest) {
return new
Employee(id,employeeRequest.getFirstName(),employeeRequest.getLastname(),employeeRequest.getEmail());
}
@Transactional
@Override
public void deleteById(long theId) {
employeeDAO.deleteById(theId);
}
}