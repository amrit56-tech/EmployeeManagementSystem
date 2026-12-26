package com.example.ems.entity;

/**
 * Project: Employee Management System
 * Author: Amritpreet Singh
 * Roll Number: 24100110009
 */

import jakarta.persistence.*;

@Entity
@Table(name = "employees")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    private String email;
    private String dept;
    private Integer salary;

    public Employee() {}

    public Employee(String name, String email, String dept, Integer salary) {
        this.name = name;
        this.email = email;
        this.dept = dept;
        this.salary = salary;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getDept() { return dept; }
    public void setDept(String dept) { this.dept = dept; }
    public Integer getSalary() { return salary; }
    public void setSalary(Integer salary) { this.salary = salary; }
}
