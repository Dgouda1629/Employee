package com.example.internemployee.repository;


import org.springframework.data.jpa.repository.JpaRepository;

public interface employeeRepo<Employee> extends JpaRepository<Employee, Long> {

}
