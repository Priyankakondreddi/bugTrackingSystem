package com.chemiasoft.bugtracking.model;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Project {
	
	@Id
	@Column(name="projectId")
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long projectId;
	
	@Column(name="title",nullable=false,unique=true)
	private String projectTitle;
	
	@Column(name="description",columnDefinition = "TEXT")
	private String description;
	
	@CreationTimestamp
	@Column(name="createdTime",updatable=false)
	private LocalDateTime createdAt;
	
}
