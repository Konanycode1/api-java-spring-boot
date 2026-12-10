package com.firstjava.Api.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.firstjava.Api.model.Department;
import com.firstjava.Api.response.ApiResponse;
import com.firstjava.Api.service.DepartmentService;

@RequestMapping("/department")
@RestController
public class DepartmentController {
	
	private final DepartmentService departmentService;
	
	public  DepartmentController(DepartmentService departmentService) {
		this.departmentService = departmentService;
		
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse<Optional<Department>>> getDepartmentOne(@RequestParam Long id){
		Optional<Department> resultDepartment = departmentService.getDepartment(id);
		if(resultDepartment.isEmpty()) {
			return ResponseEntity.ok(ApiResponse.error( "Department introuvable"));
		}
		return ResponseEntity.ok(ApiResponse.ok(resultDepartment, "Department introuve"));
	}
	
	
	@GetMapping("/")
	public ResponseEntity<ApiResponse<List<Department>>> getDepartments(@RequestParam(defaultValue = "1") int page, @RequestParam(defaultValue = "10") int limit) {
        Page<Department> result = departmentService.getDepartment(page, limit);
        return ResponseEntity.ok(ApiResponse.paginated(result, "Liste des department"));
		
	}
	
	
    // Créer : POST /employee
    @PostMapping
    public ResponseEntity<ApiResponse<Department>> createDepartment(@RequestBody Department department) {
    	department.setId(null);
        Department saved = departmentService.saveDepartment(department);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok(saved, "department créé"));
    }
    
    
    @PutMapping("/{idDepartment}")
    public ResponseEntity<ApiResponse<Department>> putDepartment(@RequestParam Long idDepartment, @RequestBody Department department) {
    	return departmentService.getDepartment(idDepartment)
                .map(current -> {
                    if (department.getName() != null) current.setName(department.getName());
                    if (department.getDescription() != null)  current.setDescription(department.getDescription());
                    
                    Department updated = departmentService.saveDepartment(current);
                    return ResponseEntity.ok(ApiResponse.ok(updated, "Department modifié"));
                })
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(ApiResponse.error("Department " + idDepartment+ " introuvable")));
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Department>> deletedDepartment(@RequestParam Long id){
    	
    	Optional<Department> getDepartOptional = departmentService.getDepartment(id);
    	if(getDepartOptional.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("Department " + id + " introuvable"));
    	}
    	departmentService.deleteDepartment(id);
    	return ResponseEntity.ok(ApiResponse.ok(null, "Department supprimé"));
    }
    
	
	
	

}
