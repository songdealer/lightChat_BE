package com.ming.ming.login.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ming.ming.login.model.LoginRequestDto;
import com.ming.ming.login.model.LoginResponseDto;
import com.ming.ming.user.entity.UserEntity;
import com.ming.ming.user.service.UserService;
import com.ming.ming.utils.JWTIssuer;
import com.ming.ming.utils.JwtProperties;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/")
@RequiredArgsConstructor
public class LoginController {

	private final UserService userService;
	private final JWTIssuer jwtIssuer;
	
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody LoginRequestDto loginRequestDto) {
		System.out.println("/login, dto: " + loginRequestDto.getEmail());
		try {
			UserEntity userEntity = userService.loginUser(loginRequestDto);
			
			String accessToken = jwtIssuer.issueAccessToken(userEntity);
			if(accessToken == null) return ResponseEntity.badRequest().build();
			
			LoginResponseDto response = LoginResponseDto.builder()
					.accessToken(accessToken)
					.expired_in(JwtProperties.EXPIRATION_TIME_ACCESS)
					.build();
			
			return ResponseEntity.ok(response);
			
		} catch (Exception e) {
			System.out.println("exception e: " + e);
			return ResponseEntity.status(401).build();
		}
	}
	
}
