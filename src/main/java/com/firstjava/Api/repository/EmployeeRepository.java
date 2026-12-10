package com.firstjava.Api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.firstjava.Api.model.Employees;

public interface EmployeeRepository extends JpaRepository<Employees, Long> {
}
