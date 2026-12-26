package com.example.ems.controller;

/**
 * Project: Employee Management System
 * Author: Amritpreet Singh
 * Roll Number: 24100110009
 */

import com.example.ems.entity.Employee;
import com.example.ems.repository.EmployeeRepository;
import com.example.ems.service.EmployeeService;
import com.example.ems.jdbc.EmployeeJdbcDao;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {
    private final EmployeeService service;
    private final EmployeeRepository repository;
    private final EmployeeJdbcDao jdbcDao;

    public EmployeeController(EmployeeService service, EmployeeRepository repository, EmployeeJdbcDao jdbcDao) {
        this.service = service;
        this.repository = repository;
        this.jdbcDao = jdbcDao;
    }

    // JPA CRUD endpoints
    @PostMapping public Employee add(@RequestBody Employee e) { return service.add(e); }
    @GetMapping public List<Employee> getAll() { return service.getAll(); }
    @GetMapping("/{id}") public Employee getById(@PathVariable Integer id) { return service.getById(id); }
    @PutMapping("/{id}") public Employee update(@PathVariable Integer id, @RequestBody Employee e) { return service.update(id, e); }
    @DeleteMapping("/{id}") public String delete(@PathVariable Integer id) {
        service.delete(id);
        return "Employee deleted successfully";
    }

    // Custom JPA query endpoints
    @GetMapping("/department/{dept}") public List<Employee> byDepartment(@PathVariable String dept) { return repository.getEmpByDept(dept); }
    @GetMapping("/above-salary/{amount}") public List<Employee> aboveSalary(@PathVariable Integer amount) { return repository.getEmpAboveSalary(amount); }
    @GetMapping("/search") public List<Employee> search(@RequestParam String name) { return repository.searchByName(name); }
    @GetMapping("/salary-between") public List<Employee> salaryBetween(@RequestParam Integer min, @RequestParam Integer max) { return repository.findBySalaryBetween(min, max); }
    @GetMapping("/highest-salary") public Integer highestSalary() { return repository.getHighestSalary(); }
    @GetMapping("/lowest-salary") public Integer lowestSalary() { return repository.getLowestSalary(); }
    @GetMapping("/total-salary") public Long totalSalary() { return repository.getTotalSalary(); }

    // JDBC CRUD endpoints (same employees table)
    @PostMapping("/jdbc") public String jdbcAdd(@RequestBody Employee e) { jdbcDao.add(e); return "Added using JdbcTemplate"; }
    @GetMapping("/jdbc") public List<Employee> jdbcGetAll() { return jdbcDao.findAll(); }
    @GetMapping("/jdbc/{id}") public Employee jdbcGetById(@PathVariable int id) { return jdbcDao.findById(id); }
    @PutMapping("/jdbc/{id}") public String jdbcUpdate(@PathVariable int id, @RequestBody Employee e) {
        int rows = jdbcDao.update(id, e); return rows + " row(s) updated using JdbcTemplate";
    }
    @DeleteMapping("/jdbc/{id}") public String jdbcDelete(@PathVariable int id) {
        int rows = jdbcDao.delete(id); return rows + " row(s) deleted using JdbcTemplate";
    }
}
