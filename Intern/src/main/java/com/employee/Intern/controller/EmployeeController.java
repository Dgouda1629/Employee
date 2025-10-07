package com.employee.Intern.controller;


import com.employee.Intern.entity.Employee;
import com.employee.Intern.repo.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")


public class EmployeeController {
    @Autowired
    private EmployeeRepo employeeRepo;

    @PostMapping
    public Employee createEmployee (@RequestBody Employee employee) {
        return employeeRepo.save(employee);
    }

    @GetMapping
    public List<Employee> findAll() {
        return employeeRepo.findAll();
    }

    @PutMapping("/{id}")
    public Employee updateEmployee(@PathVariable Long id, @RequestBody Employee employeeDetails) {
        return employeeRepo.findById(id).map(employee -> {
            employee.setName(employeeDetails.getName());
            employee.setSalary(employeeDetails.getSalary());
            employee.setEmail(employeeDetails.getEmail());
            employee.setPosition(employeeDetails.getPosition());
            return employeeRepo.save(employee);
        }).orElseThrow( () -> new RuntimeException("Employee not found with id " + id));
    }
    @DeleteMapping("/{id}")
    public void deleteEmployee(@PathVariable Long id) {
        employeeRepo.deleteById(id);
    }

}
