package com.firstjava.Api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.firstjava.Api.model.Task;

public interface TaskRepository extends JpaRepository<Task, Long>{

}
