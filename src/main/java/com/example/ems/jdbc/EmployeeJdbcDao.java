package com.example.ems.jdbc;

/**
 * Project: Employee Management System
 * Author: Amritpreet Singh
 * Roll Number: 24100110009
 */

import com.example.ems.entity.Employee;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public class EmployeeJdbcDao {
    private final JdbcTemplate jdbcTemplate;

    public EmployeeJdbcDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Employee> rowMapper = (rs, rowNum) -> {
        Employee e = new Employee();
        e.setId(rs.getInt("id"));
        e.setName(rs.getString("name"));
        e.setEmail(rs.getString("email"));
        e.setDept(rs.getString("dept"));
        e.setSalary(rs.getInt("salary"));
        return e;
    };

    public int add(Employee e) {
        return jdbcTemplate.update(
            "INSERT INTO employees(name,email,dept,salary) VALUES(?,?,?,?)",
            e.getName(), e.getEmail(), e.getDept(), e.getSalary());
    }

    public List<Employee> findAll() {
        return jdbcTemplate.query("SELECT * FROM employees ORDER BY id", rowMapper);
    }

    public Employee findById(int id) {
        return jdbcTemplate.queryForObject("SELECT * FROM employees WHERE id = ?", rowMapper, id);
    }

    public int update(int id, Employee e) {
        return jdbcTemplate.update(
            "UPDATE employees SET name=?, email=?, dept=?, salary=? WHERE id=?",
            e.getName(), e.getEmail(), e.getDept(), e.getSalary(), id);
    }

    public int delete(int id) {
        return jdbcTemplate.update("DELETE FROM employees WHERE id=?", id);
    }
}
