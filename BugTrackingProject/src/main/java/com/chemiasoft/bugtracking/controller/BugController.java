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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.chemiasoft.bugtracking.exception.BadResponseException;
import com.chemiasoft.bugtracking.model.Bug;
import com.chemiasoft.bugtracking.responsedto.BugResponseDto;
import com.chemiasoft.bugtracking.serviceimpl.BugService;
import com.chemiasoft.bugtracking.utility.Priority;
import com.chemiasoft.bugtracking.utility.Status;
import com.chemiasoft.bugtracking.utility.StatusCodes;

@RestController
@RequestMapping("/bugs")
@CrossOrigin(origins="http://localhost:4200")
public class BugController {

    @Autowired
    private BugService bugService;

    // Report a new bug
    @PostMapping("/report")
    public ResponseEntity<BugResponseDto> reportBug(@RequestBody Bug bug) {
    	
         Bug reportBug = bugService.reportBug(bug);
         if(reportBug==null) {
        	 throw new BadResponseException("failed to save bug wiht id:"+bug.getBugId());
         }
         return ResponseEntity.ok(new BugResponseDto("saved bug successfully",HttpStatus.CREATED.value(),StatusCodes.SUCCESS,reportBug));
    }

    // Update full bug details
    @PutMapping("/update")
    public ResponseEntity<BugResponseDto> updateBug(@RequestBody Bug bug) {
         Bug updateBug = bugService.updateBug(bug);
         if(updateBug==null) {
        	 throw new BadResponseException("failed to update bug with id:"+bug.getBugId());
         }
         return ResponseEntity.ok(new BugResponseDto("updated bug successfully",HttpStatus.CREATED.value(),StatusCodes.SUCCESS,updateBug));
    }

    // Update bug status
    @PutMapping("/{id}/status")
    public ResponseEntity<BugResponseDto> updateBugStatus(@PathVariable Long id, @RequestParam Status status) {
         Bug updateBugStatus = bugService.updateBugStatus(id, status);
         if(updateBugStatus==null) {
        	 throw new BadResponseException("failed to update bug status with id:"+id);
         }
         return ResponseEntity.ok(new BugResponseDto("updated bug successfully",HttpStatus.CREATED.value(),StatusCodes.SUCCESS,updateBugStatus));
    }

    // Update bug priority
    @PutMapping("/{id}/priority")
    public ResponseEntity<BugResponseDto> updateBugPriority(@PathVariable Long id, @RequestParam Priority priority) {
         Bug updateBugPriority = bugService.updateBugPriority(id, priority);
         if(updateBugPriority==null) {
        	 throw new BadResponseException("failed to update bug priority with id:"+id);
         }
         return ResponseEntity.ok(new BugResponseDto("saved bug successfully",HttpStatus.CREATED.value(),StatusCodes.SUCCESS,updateBugPriority));
    }

    // Get bug by ID
    @GetMapping("/{id}")
    public ResponseEntity<BugResponseDto> getBug(@PathVariable Long id) {
         Bug bug=bugService.getBug(id);
         if(bug==null) {
        	 throw new BadResponseException("failed to fetch bug with id:"+id);
         }
         return ResponseEntity.ok(new BugResponseDto("saved bug successfully",200,StatusCodes.SUCCESS,bug));
    }

    // Get all bugs
    @GetMapping("/all")
    public ResponseEntity<BugResponseDto> getAllBugs() {
         List<Bug> allBugs = bugService.getAllBugs();
         return ResponseEntity.ok(new BugResponseDto("saved bug successfully",200,StatusCodes.SUCCESS,allBugs));
    }
}