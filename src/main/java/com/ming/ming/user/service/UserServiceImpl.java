package com.ming.ming.user.service;

import java.util.List;

import org.hibernate.internal.build.AllowSysOut;
import org.springframework.stereotype.Service;

import com.ming.ming.login.model.LoginRequestDto;
import com.ming.ming.user.entity.UserEntity;
import com.ming.ming.user.model.RegisterRequestDto;
import com.ming.ming.user.repository.UserRepository;

import jakarta.security.auth.message.AuthException;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
	
	private final UserRepository userRepository;
	
	@Override
	public UserEntity registerUser(RegisterRequestDto dto) {
		String email = dto.getEmail();
		String password = dto.getPassword();
		
		UserEntity userEntity = UserEntity.builder()
				.email(email)
				.password(password)
				.build();
		
		try {
			UserEntity ret = userRepository.save(userEntity);
			
			return ret;
			
		} catch (Exception userEntityException) {
		}
		
		return null;
	}

	@Override
	public UserEntity loginUser(LoginRequestDto dto) throws Exception {
		String email = dto.getEmail();
		String password = dto.getPassword();
		
		UserEntity userEntity = userRepository.findByEmailAndPassword(email, password)
				.orElseThrow(() -> new AuthException("No User"));
		
		return userEntity;
	}
	
}
