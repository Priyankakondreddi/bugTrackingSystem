package com.chemiasoft.bugtracking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.chemiasoft.bugtracking.model.Session;
import com.chemiasoft.bugtracking.responsedto.SessionResponseDto;
import com.chemiasoft.bugtracking.serviceimpl.SessionService;
import com.chemiasoft.bugtracking.utility.StatusCodes;

@RestController
@RequestMapping("/sessions")
@CrossOrigin(origins="http://localhost:4200")
public class SessionController {
	
	@Autowired
	private SessionService sessionService;
	
	// To fetch all sessions
	@GetMapping("/all")
	public ResponseEntity<SessionResponseDto> getAllSessions() {
		List<Session> allSessions = sessionService.getAllSessions();
		return ResponseEntity.ok(new SessionResponseDto("Sessions fetched successful", HttpStatus.CREATED.value(),
				StatusCodes.SUCCESS, allSessions));
	}
	@PutMapping("/{sessionId}")
	public ResponseEntity<Void> updateSession(@PathVariable Long sessionId) {
	    sessionService.updateSession(sessionId);
	    return ResponseEntity.ok().build();
	}
}
