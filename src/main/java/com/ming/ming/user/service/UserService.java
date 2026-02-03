package com.ming.ming.user.service;

import com.ming.ming.login.model.LoginRequestDto;
import com.ming.ming.user.entity.UserEntity;
import com.ming.ming.user.model.RegisterRequestDto;

public interface UserService {
	public UserEntity registerUser(RegisterRequestDto dto);
	public UserEntity loginUser(LoginRequestDto dto) throws Exception;
}
