package com.ming.ming.utils;

import java.util.Date;

import org.springframework.stereotype.Component;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.ming.ming.user.entity.UserEntity;

@Component
public class JWTIssuer {
	public String issueAccessToken(long id) {
		long current_time = System.currentTimeMillis();
		long expires_at = current_time + JwtProperties.EXPIRATION_TIME_ACCESS;
		
		String jwtToken = JWT.create()
				.withExpiresAt(new Date(expires_at))
				.withClaim("id", id)
				.sign(Algorithm.HMAC512(JwtProperties.SECRET));
		
		return jwtToken;
	}
	
	public String issueAccessToken(UserEntity userEntity) {
		if(userEntity == null || userEntity.getId() == null) return null;
		long id = userEntity.getId();
		long current_time = System.currentTimeMillis();
		long expires_at = current_time + JwtProperties.EXPIRATION_TIME_ACCESS;
		
		String jwtToken = JWT.create()
				.withExpiresAt(new Date(expires_at))
				.withClaim("id", id)
				.sign(Algorithm.HMAC512(JwtProperties.SECRET));
		
		return jwtToken;
	}
}
