package com.firstjava.Api.model;

import java.time.*;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tasks")
@Getter
@Setter
public class Task {
	
	 	@Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    @Column(nullable = false)
	    private String title;

	    private String description;

	    @Enumerated(EnumType.STRING)
	    private TaskStatus status = TaskStatus.TODO;

	    @Enumerated(EnumType.STRING)
	    private Priority priority = Priority.MEDIUM;

	    private LocalDate dueDate;

	    private LocalDateTime createdAt;

	    @ManyToOne(optional = false)
	    @JoinColumn(name = "project_id")
	    private Project project;

	    @ManyToOne
	    @JoinColumn(name = "assignee_id")
	    private Employees assignee;

	    @PrePersist
	    void onCreate() {
	        createdAt = LocalDateTime.now();
	    }
}
