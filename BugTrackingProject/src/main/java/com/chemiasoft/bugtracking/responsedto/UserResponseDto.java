package com.chemiasoft.bugtracking.responsedto;

import java.util.List;

import com.chemiasoft.bugtracking.model.User;
import com.chemiasoft.bugtracking.utility.StatusCodes;

import lombok.Data;

@Data
public class UserResponseDto {
		private String message;
		private Integer code;
		private StatusCodes status;
		private User user;
		private List<User> listOfUsers;
		
		public UserResponseDto(String message, Integer code, StatusCodes status, User user) {
			super();
			this.message = message;
			this.code = code;
			this.status = status;
			this.user = user;
		}
		public UserResponseDto(String message, Integer code, StatusCodes status, List<User> listOfUsers) {
			super();
			this.message = message;
			this.code = code;
			this.status = status;
			this.listOfUsers = listOfUsers;
		}
		public UserResponseDto(String message, Integer code, StatusCodes status) {
			super();
			this.message = message;
			this.code = code;
			this.status = status;
		}
		
}