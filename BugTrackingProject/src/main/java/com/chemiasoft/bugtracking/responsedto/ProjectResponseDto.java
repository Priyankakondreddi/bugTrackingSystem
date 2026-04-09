package com.chemiasoft.bugtracking.responsedto;

import java.util.List;

import com.chemiasoft.bugtracking.model.Project;
import com.chemiasoft.bugtracking.utility.StatusCodes;

import lombok.Data;

@Data
public class ProjectResponseDto {
	private String message;
	private Integer code;
	private StatusCodes status;
	private Project project;
	private List<Project> listOfProjects;
	public ProjectResponseDto(String message, Integer code, StatusCodes status, List<Project> listOfProjects) {
		super();
		this.message = message;
		this.code = code;
		this.status = status;
		this.listOfProjects = listOfProjects;
	}
	public ProjectResponseDto(String message, Integer code, StatusCodes status, Project project) {
		super();
		this.message = message;
		this.code = code;
		this.status = status;
		this.project = project;
	}
	public ProjectResponseDto(String message, Integer code, StatusCodes status) {
		super();
		this.message = message;
		this.code = code;
		this.status = status;
	}
	
	
	
	
}
