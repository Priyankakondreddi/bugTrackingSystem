package com.chemiasoft.bugtracking.responsedto;

import java.util.List;

import com.chemiasoft.bugtracking.model.Bug;
import com.chemiasoft.bugtracking.utility.StatusCodes;

import lombok.Data;

@Data
public class BugResponseDto {
	private String message;
	private Integer code;
	private StatusCodes status;
	private Bug bug;
	private List<Bug> listOfBugs;
	public BugResponseDto(String message, Integer code, StatusCodes status, Bug bug) {
		this.message = message;
		this.code = code;
		this.status = status;
		this.bug = bug;
	}
	public BugResponseDto(String message, Integer code, StatusCodes status, List<Bug> listOfBugs) {
		this.message = message;
		this.code = code;
		this.status = status;
		this.listOfBugs = listOfBugs;
	}
	public BugResponseDto(String message, Integer code, StatusCodes status) {
		this.message = message;
		this.code = code;
		this.status = status;
	}
	
}
