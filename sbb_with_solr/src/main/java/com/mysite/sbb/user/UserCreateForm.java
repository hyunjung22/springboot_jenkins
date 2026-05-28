package com.mysite.sbb.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserCreateForm {

	@Size(min = 3, max = 25)
	@NotEmpty(message = "필수입력사항입니다.")
	private String username;
	
	@NotEmpty(message = "필수입력사항입니다.")
	private String password1;
	
	@NotEmpty(message = "필수입력사항입니다.")
	private String password2;
	
	@NotEmpty(message = "필수입력사항입니다.")
	@Email
	private String email;
	
}