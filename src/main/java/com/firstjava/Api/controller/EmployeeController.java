package com.firstjava.Api.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.firstjava.Api.model.Employees;
import com.firstjava.Api.response.ApiResponse;
import com.firstjava.Api.service.EmployeeService;

@RestController
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // Liste paginée : GET /employees?page=1&limit=10
    @GetMapping("/employees")
    public ResponseEntity<ApiResponse<List<Employees>>> getEmployees(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int limit) {

        Page<Employees> result = employeeService.getEmployees(page, limit);
        return ResponseEntity.ok(ApiResponse.paginated(result, "Liste des employés"));
    }

    // Un employé : GET /employee/1
    @GetMapping("/employee/{id}")
    public ResponseEntity<ApiResponse<Employees>> getEmployee(@PathVariable Long id) {
        return employeeService.getEmployee(id)
                .map(e -> ResponseEntity.ok(ApiResponse.ok(e, "Employé trouvé")))
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(ApiResponse.error("Employé " + id + " introuvable")));
    }

    // Créer : POST /employee
    @PostMapping("/employee")
    public ResponseEntity<ApiResponse<Employees>> createEmployee(@RequestBody Employees employee) {
        Employees saved = employeeService.saveEmployee(employee);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok(saved, "Employé créé"));
    }

    // Modifier : PUT /employee/1
    @PutMapping("/employee/{id}")
    public ResponseEntity<ApiResponse<Employees>> updateEmployee(
            @PathVariable Long id, @RequestBody Employees employee) {

        return employeeService.getEmployee(id)
                .map(current -> {
                    if (employee.getFirstName() != null) current.setFirstName(employee.getFirstName());
                    if (employee.getLastName() != null)  current.setLastName(employee.getLastName());
                    if (employee.getMail() != null)      current.setMail(employee.getMail());
                    if (employee.getPassword() != null)  current.setPassword(employee.getPassword());
                    Employees updated = employeeService.saveEmployee(current);
                    return ResponseEntity.ok(ApiResponse.ok(updated, "Employé modifié"));
                })
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(ApiResponse.error("Employé " + id + " introuvable")));
    }

    // Supprimer : DELETE /employee/1
    @DeleteMapping("/employee/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteEmployee(@PathVariable Long id) {
        if (employeeService.getEmployee(id).isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("Employé " + id + " introuvable"));
        }
        employeeService.deleteEmployee(id);
        return ResponseEntity.ok(ApiResponse.ok(null, "Employé supprimé"));
    }
}