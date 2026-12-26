package com.example.ems.service;

/**
 * Project: Employee Management System
 * Author: Amritpreet Singh
 * Roll Number: 24100110009
 */

import com.example.ems.entity.Employee;
import com.example.ems.repository.EmployeeRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmployeeService {
    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public Employee add(Employee employee) { return repository.save(employee); }
    public List<Employee> getAll() { return repository.findAll(); }
    public Employee getById(Integer id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Employee not found: " + id));
    }
    public Employee update(Integer id, Employee updated) {
        Employee old = getById(id);
        old.setName(updated.getName());
        old.setEmail(updated.getEmail());
        old.setDept(updated.getDept());
        old.setSalary(updated.getSalary());
        return repository.save(old);
    }
    public void delete(Integer id) { repository.delete(getById(id)); }
}
