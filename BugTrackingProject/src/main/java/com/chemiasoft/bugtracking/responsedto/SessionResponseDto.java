package com.chemiasoft.bugtracking.responsedto;

import java.util.List;

import com.chemiasoft.bugtracking.model.Session;
import com.chemiasoft.bugtracking.utility.StatusCodes;

import lombok.Data;

@Data
public class SessionResponseDto {
	private String message;
	private Integer code;
	private StatusCodes status;
	private Session session;
	private List<Session> listOfSessions;
	

	public SessionResponseDto(String message, Integer code, StatusCodes status, Session session) {
		super();
		this.message = message;
		this.code = code;
		this.status = status;
		this.session = session;
	}
	public SessionResponseDto(String message, Integer code, StatusCodes status, List<Session> listOfSessions) {
		super();
		this.message = message;
		this.code = code;
		this.status = status;
		this.listOfSessions = listOfSessions;
	}


	
	
	
}
