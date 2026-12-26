# Spring Boot Employee Management System

**Developed by:** Amritpreet Singh  
**Roll Number:** 24100110009

A single practice project combining Spring Boot, Spring Data JPA, JPQL, JdbcTemplate and CRUD operations. This repository is an academic learning project that demonstrates concepts practised in class along with additional integration into one application.

## Author
- **Name:** Amritpreet Singh
- **Roll Number:** 24100110009

## Requirements
- JDK 21
- Maven 3.9+

## Run
From this folder:

```bash
mvn spring-boot:run
```

The application runs at `http://localhost:8080`.
H2 console: `http://localhost:8080/h2-console`  
JDBC URL: `jdbc:h2:mem:employeedb`  
Username: `sa`  
Password: leave blank.

## Sample employee JSON
```json
{
  "name": "Aman Sharma",
  "email": "aman@example.com",
  "dept": "IT",
  "salary": 45000
}
```

## Main API endpoints
| Method | URL | Purpose |
|---|---|---|
| POST | `/api/employees` | Add employee using JPA |
| GET | `/api/employees` | Get all employees using JPA |
| GET | `/api/employees/1` | Get employee by ID |
| PUT | `/api/employees/1` | Update employee |
| DELETE | `/api/employees/1` | Delete employee |
| GET | `/api/employees/department/IT` | Search by department |
| GET | `/api/employees/above-salary/30000` | Salary greater than or equal to amount |
| GET | `/api/employees/search?name=aman` | Search name using LIKE |
| GET | `/api/employees/salary-between?min=20000&max=60000` | Salary range |
| GET | `/api/employees/highest-salary` | Maximum salary |
| GET | `/api/employees/lowest-salary` | Minimum salary |
| GET | `/api/employees/total-salary` | Sum of salaries |
| POST | `/api/employees/jdbc` | Insert using JdbcTemplate |
| GET | `/api/employees/jdbc` | List using JdbcTemplate |
| GET | `/api/employees/jdbc/1` | Find by ID using JdbcTemplate |
| PUT | `/api/employees/jdbc/1` | Update using JdbcTemplate |
| DELETE | `/api/employees/jdbc/1` | Delete using JdbcTemplate |

## Notes
- JPA and JdbcTemplate both use the same `employees` table.
- Use either the JPA routes or the `/jdbc` routes to practise the two approaches.
- The database is in-memory; data resets when the application stops.
- This is a learning/demo project, not production-ready validation or error handling.
