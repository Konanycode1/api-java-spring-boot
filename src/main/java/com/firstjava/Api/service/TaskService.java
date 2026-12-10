package com.firstjava.Api.service;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;


import com.firstjava.Api.model.Task;
import com.firstjava.Api.repository.TaskRepository;

@Service
public class TaskService {
	
	private final TaskRepository taskRepository;
	
	public TaskService(TaskRepository taskRepository) {
		this.taskRepository = taskRepository;
	}
	
	 public Optional<Task> getTask(final Long id) {
	        return taskRepository.findById(id);
	 }

	 public Page<Task> getTask(int page, int limit) {
	        return taskRepository.findAll(PageRequest.of(page - 1, limit));
	 }

	 public void deleteTask(final Long id) {
		 taskRepository.deleteById(id);
	 }

	 public Task saveTask(Task task) {
		 Task savedTask = taskRepository.save(task);
	        return savedTask;
	 }
	 
}
