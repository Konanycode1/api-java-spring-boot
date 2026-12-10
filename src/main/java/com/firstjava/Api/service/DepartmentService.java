package com.firstjava.Api.service;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.firstjava.Api.model.Department;
import com.firstjava.Api.repository.DepartmentRepository;

@Service
public class DepartmentService {
	
	private final DepartmentRepository departmentRepository;
	
	public  DepartmentService(DepartmentRepository departmentRepository) {
		this.departmentRepository = departmentRepository;
		
	}
	
	 public Optional<Department> getDepartment(final Long id) {
	        return departmentRepository.findById(id);
	 }

	 public Page<Department> getDepartment(int page, int limit) {
	        return departmentRepository.findAll(PageRequest.of(page - 1, limit));
	 }

	 public void deleteDepartment(final Long id) {
		 departmentRepository.deleteById(id);
	 }

	 public Department saveDepartment(Department department) {
	        Department savedDepartment = departmentRepository.save(department);
	        return savedDepartment;
	 }
}
