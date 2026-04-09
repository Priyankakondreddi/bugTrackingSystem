package com.chemiasoft.bugtracking.errorResponseDto;

import com.chemiasoft.bugtracking.utility.StatusCodes;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class ErrorResponseDto {
	private String message;
	private Integer code;
	private StatusCodes status;
	
}
