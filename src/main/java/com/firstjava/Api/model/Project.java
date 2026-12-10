package com.firstjava.Api.model;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "projects")
@Setter
@Getter
public class Project {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false)
	private String name;
	
	private String description;
	
	private LocalDate startDate;

    private LocalDate endDate;
    
    @Enumerated(EnumType.STRING)
    private ProjectStatus status = ProjectStatus.PLANNED;
    
    @ManyToMany
    @JoinTable(name = "project_members",joinColumns = @JoinColumn(name = "project_id"),inverseJoinColumns = @JoinColumn(name = "employee_id"))
    private Set<Employees> members = new HashSet<>();
	
}
