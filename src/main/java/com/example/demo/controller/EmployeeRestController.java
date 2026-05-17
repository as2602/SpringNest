package com.example.demo.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.entity.Employee;
import com.example.demo.request.EmployeeRequest;
import com.example.demo.service.EmployeeService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
@RestController
@RequestMapping("/api/employee")
@Tag(name="Employee Rest API Enpoints",description = "Operations related to employees.")
public class EmployeeRestController {
private EmployeeService employeeService;
@Autowired
public EmployeeRestController(EmployeeService theEmployeeService) {
employeeService=theEmployeeService;
}
@Operation(summary = "Get all employees",description="Retrieve a list of all employees.")
@ResponseStatus(HttpStatus.OK)
@GetMapping()
public List<Employee> findAll(){return employeeService.findAll();}
@Operation(summary = "Fetch single employee", description="Get a single employee from databse.")
@ResponseStatus(HttpStatus.OK)
@GetMapping("/{employeeId}")
public Employee getEmployee(@PathVariable @Min(value=1)long employeeId) {
Employee theEmployee = employeeService.findById(employeeId);
return theEmployee;
}
@Operation(summary="Create a new employee",description="Add a new employee to the database.")
@ResponseStatus(HttpStatus.CREATED)
@PostMapping
public Employee addEmployee(@Valid @RequestBody EmployeeRequest
theEmployee) {
Employee dbEmployee = employeeService.save(theEmployee);
return dbEmployee;
}
@Operation(summary="update an employee", description= "Update the details of a current employee.")
@ResponseStatus(HttpStatus.OK)
@PutMapping("/{employeeId}")
public Employee updateEmployee(@PathVariable @Min(value=1)long
employeeId,@Valid @RequestBody EmployeeRequest employeeRequest) {
Employee dbEmployee = employeeService.update(employeeId,
employeeRequest);
return dbEmployee;
}
@Operation(summary = "Delete a employee",description= "Delete an existing employee from database")
@ResponseStatus(HttpStatus.NO_CONTENT)
@DeleteMapping("/{employeeId}")
public void deleteEmployee(@PathVariable @Min(value=1) long employeeId) {
employeeService.deleteById(employeeId);
}
}
