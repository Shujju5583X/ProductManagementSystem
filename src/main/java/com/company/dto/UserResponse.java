package com.company.dto;

import com.company.entity.Users;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
public class UserResponse {

	private int user_id;
	private String username;
	private String email;
	private String role;

	public UserResponse(Users user) {
		this.user_id = user.getUser_id();
		this.username = user.getUsername();
		this.email = user.getEmail();
		this.role = user.getRole();
	}
}
