package com.example.demo.dao;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import com.example.demo.entity.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
@Repository
public class EmployeeDAOJpaImpl implements EmployeeDAO{
private EntityManager entityManager;
@Autowired
public EmployeeDAOJpaImpl(EntityManager theEntityManager) {
entityManager = theEntityManager;
}
@Override
public List<Employee> findAll(){
//Create a query
TypedQuery<Employee> theQuery = entityManager.createQuery("from Employee",Employee.class);
//Execute the query and get the results list
List<Employee> employees = theQuery.getResultList();
//return the records
return employees;
}
@Override
public Employee findById(long theId) {
Employee theEmployee = entityManager.find(Employee.class, theId);
return theEmployee;
}
@Override
public Employee save(Employee theEmployee) {
Employee dbEmployee = entityManager.merge(theEmployee);
return dbEmployee;
}
@Override
public void deleteById(long theId) {
Employee theEmployee = entityManager.find(Employee.class, theId);
entityManager.remove(theEmployee);
}
}