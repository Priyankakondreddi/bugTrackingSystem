package com.chemiasoft.bugtracking.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chemiasoft.bugtracking.exception.EntityNotFoundException;
import com.chemiasoft.bugtracking.exception.InvalidDetailsException;
import com.chemiasoft.bugtracking.exception.ResourceNotFoundException;
import com.chemiasoft.bugtracking.model.Project;
import com.chemiasoft.bugtracking.repository.ProjectRepo;

@Service
public class ProjectService {

	@Autowired
	private ProjectRepo projectRepo;

	public Project createProject(Project project) {
		if (project.getProjectTitle()!=null && !project.getProjectTitle().isBlank() && project.getDescription()!=null && !project.getDescription().isBlank() ) {
			return projectRepo.save(project);
		}
		throw new InvalidDetailsException("Description and Title should not be empty");
	}

	public Project getProject(Long id) {
		return projectRepo.findById(id)
				.orElseThrow(() -> new EntityNotFoundException("No Project found with id:"+id));
	}

	public List<Project> getAllProjects() {
		 List<Project> allProjects= projectRepo.findAll();
		 if(!allProjects.isEmpty()) {
			 return allProjects;
		 }
		 throw new ResourceNotFoundException("no Project available");
	}
}
