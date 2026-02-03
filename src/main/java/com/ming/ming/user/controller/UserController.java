package com.ming.ming.user.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ming.ming.user.entity.UserEntity;
import com.ming.ming.user.model.RegisterRequestDto;
import com.ming.ming.user.model.RegisterResponseDto;
import com.ming.ming.user.service.UserService;
import com.ming.ming.utils.JWTIssuer;
import com.ming.ming.utils.JwtProperties;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {
	
	private final UserService userService;
	private final JWTIssuer jwtIssuer;
	
	@PostMapping("/register")
	public ResponseEntity<?> register(@RequestBody RegisterRequestDto registerRequestDto) {
		System.out.println("/user/register, dto: " + registerRequestDto.getEmail());
		UserEntity userEntity = userService.registerUser(registerRequestDto);
		
		String accessToken = jwtIssuer.issueAccessToken(userEntity);

		if(accessToken == null) return ResponseEntity.badRequest().build();
		
		RegisterResponseDto response = RegisterResponseDto.builder()
		.accessToken(accessToken)
		.expired_in(JwtProperties.EXPIRATION_TIME_ACCESS)
		.build();
		
		return ResponseEntity.ok(response);
	}
}
