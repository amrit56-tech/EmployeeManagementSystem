package com.example.ems.repository;

/**
 * Project: Employee Management System
 * Author: Amritpreet Singh
 * Roll Number: 24100110009
 */

import com.example.ems.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
    // Derived query methods
    List<Employee> findByName(String name);
    List<Employee> findByDept(String dept);
    List<Employee> findBySalaryBetween(Integer min, Integer max);
    List<Employee> findBySalaryGreaterThanEqual(Integer amount);
    List<Employee> findByNameStartingWith(String prefix);
    List<Employee> findByNameContainingIgnoreCase(String text);
    List<Employee> findBySalaryOrderBySalaryDesc(Integer salary);

    // JPQL queries similar to the class examples
    @Query("SELECT e FROM Employee e")
    List<Employee> getEmployees();

    @Query("SELECT e FROM Employee e WHERE e.id = :id")
    Employee getEmployee(@Param("id") Integer id);

    @Query("SELECT e FROM Employee e WHERE e.dept = :dept")
    List<Employee> getEmpByDept(@Param("dept") String dept);

    @Query("SELECT e FROM Employee e WHERE e.salary >= :amount")
    List<Employee> getEmpAboveSalary(@Param("amount") Integer amount);

    @Query("SELECT e FROM Employee e WHERE LOWER(e.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<Employee> searchByName(@Param("name") String name);

    @Query("SELECT MAX(e.salary) FROM Employee e")
    Integer getHighestSalary();

    @Query("SELECT MIN(e.salary) FROM Employee e")
    Integer getLowestSalary();

    @Query("SELECT COALESCE(SUM(e.salary), 0) FROM Employee e")
    Long getTotalSalary();
}
