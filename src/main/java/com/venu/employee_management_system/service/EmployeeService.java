package com.venu.employee_management_system.service;

import com.venu.employee_management_system.dto.EmployeeRequest;
import com.venu.employee_management_system.dto.EmployeeUpdateRequest;
import com.venu.employee_management_system.exception.EmployeeNotFoundException;
import com.venu.employee_management_system.model.Employee;
import com.venu.employee_management_system.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

//    public Employee addEmployee(Employee employee){
//        return employeeRepository.save(employee);
//    }

    public List<Employee> getAllEmployees(){
        return employeeRepository.findAll();
    }

    public Employee getEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee not found with id: " + id));
    }


    public Employee updateEmployee(Long id, EmployeeUpdateRequest employeeUpdateRequest) {

        Employee existingEmployee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        existingEmployee.setName(employeeUpdateRequest.name());
        existingEmployee.setSalary(employeeUpdateRequest.salary());
        existingEmployee.setDepartment(employeeUpdateRequest.department());

        return employeeRepository.save(existingEmployee);
    }


    public void deleteEmployee(Long id) {
        if (!employeeRepository.existsById(id)) {
            throw new RuntimeException("Employee not found");
        }
        employeeRepository.deleteById(id);
    }

    public Employee addEmployee(EmployeeRequest employeeRequest){
        Employee employee= new Employee();
        employee.setName(employeeRequest.name());
        employee.setEmail(employeeRequest.email());
        employee.setDepartment(employeeRequest.department());
        employee.setSalary(employeeRequest.salary());
        employee= employeeRepository.save(employee);

        String employeeId = "EMP" + String.format("%03d", employee.getId());

        employee.setEmployeeId(employeeId);
        employee = employeeRepository.save(employee);

        return  employeeRepository.save(employee);
    }

}
