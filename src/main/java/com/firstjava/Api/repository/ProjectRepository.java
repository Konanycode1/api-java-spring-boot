package com.firstjava.Api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.firstjava.Api.model.Project;

public interface ProjectRepository extends JpaRepository<Project, Long> {

}
