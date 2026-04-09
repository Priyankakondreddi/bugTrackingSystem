package com.chemiasoft.bugtracking.responsedto;

import java.util.List;

import com.chemiasoft.bugtracking.model.Comment;
import com.chemiasoft.bugtracking.utility.StatusCodes;

import lombok.Data;

@Data
public class CommentResponseDto {
	private String message;
	private Integer code;
	private StatusCodes status;
	private Comment comment;
	private List<Comment> listOfComments;
	public CommentResponseDto(String message, Integer code, StatusCodes status) {
		super();
		this.message = message;
		this.code = code;
		this.status = status;
	}
	public CommentResponseDto(String message, Integer code, StatusCodes status, Comment comment) {
		super();
		this.message = message;
		this.code = code;
		this.status = status;
		this.comment = comment;
	}
	public CommentResponseDto(String message, Integer code, StatusCodes status, List<Comment> listOfComments) {
		super();
		this.message = message;
		this.code = code;
		this.status = status;
		this.listOfComments = listOfComments;
	}
	
	
}
