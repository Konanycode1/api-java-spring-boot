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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


import com.firstjava.Api.model.Task;
import com.firstjava.Api.response.ApiResponse;
import com.firstjava.Api.service.TaskService;

@RestController
public class TaskController {
	
	private final TaskService taskService;
	
	public TaskController(TaskService taskService) {
		this.taskService = taskService;
	}
	
	@PostMapping("/task")
	public ResponseEntity<ApiResponse<Task>> createTask(@RequestBody Task task) {
		task.setId(null);
		Task saveTask = taskService.saveTask(task);
		return ResponseEntity.status(HttpStatus.OK)
				.body(ApiResponse.ok(saveTask,"Task cree !!!"));
		
	}
	
	@GetMapping("/task")
	public ResponseEntity<ApiResponse<List<Task>>> getTasks(@RequestParam int page, @RequestParam int limit){
		
		Page<Task> result = taskService.getTask(page, limit);
		return ResponseEntity.status(HttpStatus.OK)
				.body(ApiResponse.paginated(result,"Task cree !!!"));
		
	}
	
	@GetMapping("/task/{id}")
	public ResponseEntity<ApiResponse<Optional<Task>>> getTaskOne(@RequestParam Long id ){
		Optional<Task> getOptional = taskService.getTask(id);
		if(getOptional.isEmpty()) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST)
					.body(ApiResponse.error("Task introuvable !!!"));
		}
		return ResponseEntity.ok(ApiResponse.ok(getOptional, "liste Task !!! "));
	}
	
	@PutMapping("task/{id}")
    public ResponseEntity<ApiResponse<Task>> putTask(@RequestParam Long id, @RequestBody Task task) {
    	return taskService.getTask(id)
                .map(current -> {
                    if (task.getTitle() != null) current.setTitle(task.getTitle());
                    if (task.getStatus() != null)  current.setStatus(task.getStatus());
                    if (task.getPriority() != null)  current.setPriority(task.getPriority());
                    if (task.getDueDate() != null)  current.setDueDate(task.getDueDate());
                    if (task.getProject() != null)  current.setProject(task.getProject());
                    if (task.getAssignee() != null)  current.setAssignee(task.getAssignee());
                    if (task.getDescription() != null)  current.setDescription(task.getDescription());
                    
                    Task updated = taskService.saveTask(current);
                    return ResponseEntity.ok(ApiResponse.ok(updated, "Task modifié"));
                })
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(ApiResponse.error("Task " + id+ " introuvable")));
    }
    
    @DeleteMapping("task/{id}")
    public ResponseEntity<ApiResponse<Task>> deletedTask(@RequestParam Long id){
    	
    	Optional<Task> getDepartOptional = taskService.getTask(id);
    	if(getDepartOptional.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("Department " + id + " introuvable"));
    	}
    	taskService.deleteTask(id);
    	return ResponseEntity.ok(ApiResponse.ok(null, "Task supprimé"));
    }
	
	
}
