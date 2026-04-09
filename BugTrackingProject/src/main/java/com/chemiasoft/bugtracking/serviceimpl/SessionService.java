package com.chemiasoft.bugtracking.serviceimpl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chemiasoft.bugtracking.exception.EntityNotFoundException;
import com.chemiasoft.bugtracking.exception.InvalidStateException;
import com.chemiasoft.bugtracking.exception.ResourceNotFoundException;
import com.chemiasoft.bugtracking.model.Session;
import com.chemiasoft.bugtracking.repository.UserSessionRepo;

@Service
public class SessionService {
	@Autowired
	private UserSessionRepo sessionRepo;
	
	public List<Session> getAllSessions(){
		List<Session> allSessions = sessionRepo.findAll();
		if(allSessions.isEmpty()) {
			throw new ResourceNotFoundException("No user sessions found");
		}
		return allSessions;
	}

	public void updateSession(Long sessionId) {

	    Session session = sessionRepo.findById(sessionId)
	        .orElseThrow(() -> new EntityNotFoundException("Session not found"));

	    if (!session.getIsActive()) {
	        throw new InvalidStateException("Session is inactive");
	    }

	    session.setLastActivityTime(LocalDateTime.now());

	    sessionRepo.save(session);
	}
}
