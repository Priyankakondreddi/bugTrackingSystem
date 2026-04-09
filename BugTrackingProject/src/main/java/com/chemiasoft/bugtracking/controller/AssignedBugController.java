package com.chemiasoft.bugtracking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.chemiasoft.bugtracking.exception.BadResponseException;
import com.chemiasoft.bugtracking.model.AssignedBug;
import com.chemiasoft.bugtracking.responsedto.AssignedBugResponseDto;
import com.chemiasoft.bugtracking.serviceimpl.AssignedBugService;
import com.chemiasoft.bugtracking.utility.StatusCodes;

@RestController
@RequestMapping("/assigned-bugs")
@CrossOrigin(origins="http://localhost:4200")
public class AssignedBugController {

    @Autowired
    private AssignedBugService assignedBugService;


    // ASSIGN BUG
    @PostMapping
    public ResponseEntity<AssignedBugResponseDto> assignBug(@RequestBody AssignedBug bug) {
         AssignedBug assignBug = assignedBugService.assignBug(bug);
         if(assignBug==null) {
        	 throw new BadResponseException("failed to save assigned bug wiht id:"+bug.getTaskId());
         }
         return ResponseEntity.ok(new AssignedBugResponseDto("saved assigned bug successfully",HttpStatus.CREATED.value(),StatusCodes.SUCCESS,assignBug));
    }

    // UPDATE ASSIGNED BUG
    @PutMapping
    public ResponseEntity<AssignedBugResponseDto> updateBug(@RequestBody AssignedBug bug) {
         AssignedBug updateBug = assignedBugService.updateBug(bug);
         if(updateBug==null) {
        	 throw new BadResponseException("failed to update assigned bug wiht id:"+bug.getTaskId());
         }
         return ResponseEntity.ok(new AssignedBugResponseDto("saved assigned bug successfully",200,StatusCodes.SUCCESS,updateBug));
    }


    // GET ASSIGNED BUG BY ID
    @GetMapping("/{id}")
    public ResponseEntity<AssignedBugResponseDto> getAssignedBug(@PathVariable Long id) {
         AssignedBug assignedBug = assignedBugService.getAssignedBug(id);
         if(assignedBug==null) {
        	 throw new BadResponseException("failed to fetch assignedbug wiht id:"+id);
         }
         return ResponseEntity.ok(new AssignedBugResponseDto("saved assigned bug successfully",200,StatusCodes.SUCCESS,assignedBug));
    }


    // GET ALL ASSIGNED BUGS
    @GetMapping
    public ResponseEntity<AssignedBugResponseDto> getAllAssignedBugs() {
         List<AssignedBug> allBugs=assignedBugService.getAllAssignedBugs();

         return ResponseEntity.ok(new AssignedBugResponseDto("saved assigned bug successfully",200,StatusCodes.SUCCESS,allBugs));
    }

}
