package com.chemiasoft.bugtracking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.chemiasoft.bugtracking.exception.BadResponseException;
import com.chemiasoft.bugtracking.model.Project;
import com.chemiasoft.bugtracking.responsedto.ProjectResponseDto;
import com.chemiasoft.bugtracking.serviceimpl.ProjectService;
import com.chemiasoft.bugtracking.utility.StatusCodes;

@RestController
@RequestMapping("/projects")
@CrossOrigin(origins="http://localhost:4200")
public class ProjectController {

    @Autowired
    private ProjectService projectService;

    // Create a new project
    @PostMapping("/create")
    public ResponseEntity<ProjectResponseDto> createProject(@RequestBody Project project) {

    	System.out.println(project.getProjectTitle()+" "+project.getDescription());
          Project projectSaved= projectService.createProject(project);
          if(projectSaved==null) {
         	 throw new BadResponseException("failed to save project wiht id:");
          }
          return ResponseEntity.ok(new ProjectResponseDto("saved project successfully",200,StatusCodes.SUCCESS,projectSaved));
     }
    // Get a project by ID
    @GetMapping("/{id}")
    public ResponseEntity<ProjectResponseDto> getProject(@PathVariable Long id) {

        Project project = projectService.getProject(id);
        if(project==null) {
        	 throw new BadResponseException("failed to save bug wiht id:"+id);
         }
         return ResponseEntity.ok(new ProjectResponseDto("retrieved project successfully",200,StatusCodes.SUCCESS,project));
    }
    // Get all projects
    @GetMapping("/all")
    public ResponseEntity<ProjectResponseDto> getAllProjects() {
    	List<Project> allProjects = projectService.getAllProjects();
        return ResponseEntity.ok(new ProjectResponseDto("retrieved projects successfully",200,StatusCodes.SUCCESS,allProjects));
   }
}
