package com.ming.ming.utils;

public interface JwtProperties {
	String SECRET = "SecretCode";
	int EXPIRATION_TIME_ACCESS = 900000;
	int EXPIRATION_TIME_REFRESH = 1209600000;
	String TOKEN_PREFIX = "Bearer ";
	String HEADER_STRING = "Authorization";
}
