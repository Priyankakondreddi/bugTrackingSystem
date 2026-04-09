package com.chemiasoft.bugtracking.responsedto;

import java.util.List;

import com.chemiasoft.bugtracking.model.AssignedBug;
import com.chemiasoft.bugtracking.utility.StatusCodes;

import lombok.Data;

@Data
public class AssignedBugResponseDto {

	private String message;
	private Integer code;
	private StatusCodes status;
	private AssignedBug bug;
	private List<AssignedBug> listOfBugs;
	public AssignedBugResponseDto(String message, Integer code, StatusCodes status, AssignedBug bug) {
		super();
		this.message = message;
		this.code = code;
		this.status = status;
		this.bug = bug;
	}
	public AssignedBugResponseDto(String message, Integer code, StatusCodes status, List<AssignedBug> listOfBugs) {
		super();
		this.message = message;
		this.code = code;
		this.status = status;
		this.listOfBugs = listOfBugs;
	}
	public AssignedBugResponseDto(String message, Integer code, StatusCodes status) {
		super();
		this.message = message;
		this.code = code;
		this.status = status;
	}
	
	
	
}
