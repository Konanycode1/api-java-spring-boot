package com.firstjava.Api.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.firstjava.Api.model.Department;
import com.firstjava.Api.model.Employees;
import com.firstjava.Api.repository.DepartmentRepository;
import com.firstjava.Api.repository.EmployeeRepository;


import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Service
public class EmployeeService {

	private final EmployeeRepository employeeRepository;
	private final DepartmentRepository departmentRepository;


    public EmployeeService(EmployeeRepository employeeRepository, DepartmentRepository departmentRepository) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository = departmentRepository;
        
    }
    
    
    public Optional<Employees> getEmployee(final Long id) {
        return employeeRepository.findById(id);
    }

    public Page<Employees> getEmployees(int page, int limit) {
        return employeeRepository.findAll(PageRequest.of(page - 1, limit));
    }

    public void deleteEmployee(final Long id) {
        employeeRepository.deleteById(id);
    }

    public Employees saveEmployee(Employees employee) {
        Employees savedEmployee = employeeRepository.save(employee);
        return savedEmployee;
    }
    
    public Employees assignDepartment(Long employeeId, Long departmentId) {
    	 Optional<Employees> employeeOptional = employeeRepository.findById(employeeId);
    	 if(employeeOptional.isEmpty()) {
    		 throw new RuntimeException("Employé " + employeeId + " introuvable");
    	 }
    	 
    	 Optional <Department> depaOptional = departmentRepository.findById(departmentId);
    	 if (depaOptional.isEmpty()) {
             throw new RuntimeException("Département " + departmentId + " introuvable");
         }

    	 Employees employee = employeeOptional.get();
    	 Department department = depaOptional.get();
    	 
    	// 3. Vérifier qu'il n'est pas déjà dans ce département
         if (employee.getDepartment() != null
                 && employee.getDepartment().getId().equals(departmentId)) {
             throw new RuntimeException("L'employé est déjà dans ce département");
         }
         
      // 4. Affecter et enregistrer
         employee.setDepartment(department);
         return employeeRepository.save(employee);
         
    	 
    	
    }
}