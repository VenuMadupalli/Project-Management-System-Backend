# Employee Management System – Build Guide (Spring Boot)

This file is a **practical step-by-step guide** to build the Employee Management System backend.
Follow the steps in order while coding. This is NOT exam theory.

---

## STEP 0: Project Setup

### Create Spring Boot Project
- Project: Maven
- Language: Java
- Dependencies:
  - Spring Web
  - Spring Data JPA
  - MySQL Driver
  - Lombok

### Base Package
com.venu.employee_management_system

Run the application once to ensure it starts without errors.

---

## STEP 1: Create Package Structure

Create the following packages:

employee-management-system
│
├── controller
├── service
├── repository
├── model
├── dto

Rule:
- Controller → Service → Repository
- Never skip layers

---

## STEP 2: Create Employee Entity

Location:
model/Employee.java

Responsibilities:
- Represents database table
- Contains only fields and JPA mappings

Fields:
- id (primary key)
- employeeId (business id)
- name
- email
- department
- salary

Use:
- @Entity
- @Id
- @GeneratedValue(strategy = IDENTITY)
- Lombok annotations

---

## STEP 3: Configure Database

File:
application.properties

Add:
- datasource URL
- username
- password
- JPA properties
- ddl-auto = update

Verify DB connection on startup.

---

## STEP 4: Create Repository Layer

Location:
repository/EmployeeRepository.java

Responsibilities:
- Database operations only
- No business logic

Implementation:
- Interface
- Extends JpaRepository<Employee, Integer>

---

## STEP 5: Create Service Interface

Location:
service/EmployeeService.java

Declare methods:
- addEmployee
- getAllEmployees
- getEmployeeById
- updateEmployee
- deleteEmployee

No annotations here.

---

## STEP 6: Create Service Implementation

Location:
service/EmployeeServiceImpl.java

Responsibilities:
- Business logic
- Repository interaction

Annotations:
- @Service

Inject:
- EmployeeRepository

---

## STEP 7: Create DTOs

Location:
dto/EmployeeRequest.java

Purpose:
- Accept API input
- Avoid exposing entity

Fields:
- name
- email
- department
- salary

---

## STEP 8: Create Controller Layer

Location:
controller/EmployeeController.java

Annotations:
- @RestController
- @RequestMapping("/api/employees")

Endpoints:
- POST    /api/employees
- GET     /api/employees
- GET     /api/employees/{id}
- PUT     /api/employees/{id}
- DELETE  /api/employees/{id}

Controller must call ONLY service layer.

---

## STEP 9: Test Using Postman

Test order:
1. Add employee
2. Get all employees
3. Get by ID
4. Update employee
5. Delete employee

---

## STEP 10: Exception Handling (Optional)

Create:
- EmployeeNotFoundException
- Global handler using @ControllerAdvice

Purpose:
- Clean error responses
- Proper HTTP status codes

---

## STEP 11: Final Check

- No logic in controller
- No controller → repository calls
- Application runs without errors

---

## NEXT FEATURES

- Pagination & sorting
- Search
- Auto employeeId generation
- Spring Security
- Frontend integration

---

This file is your **development roadmap**.
