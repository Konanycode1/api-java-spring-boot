package com.firstjava.Api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.firstjava.Api.model.Department;

public interface DepartmentRepository extends JpaRepository<Department, Long> {

}
