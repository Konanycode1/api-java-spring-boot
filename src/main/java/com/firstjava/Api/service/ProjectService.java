package com.firstjava.Api.service;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;


import com.firstjava.Api.model.Project;
import com.firstjava.Api.repository.ProjectRepository;

@Service
public class ProjectService {
	
	private final ProjectRepository projectRepository;
	
	public ProjectService (ProjectRepository projectRepository) {
		this.projectRepository = projectRepository;
	}
	
	 public Optional<Project> getDepartment(final Long id) {
	        return projectRepository.findById(id);
	 }

	 public Page<Project> getProject(int page, int limit) {
	        return projectRepository.findAll(PageRequest.of(page - 1, limit));
	 }

	 public void deleteProject(final Long id) {
		 projectRepository.deleteById(id);
	 }

	 public Project saveProject(Project project) {
		 Project savedProject = projectRepository.save(project);
	        return savedProject;
	 }
	 

}
