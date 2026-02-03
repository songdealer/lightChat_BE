package com.ming.ming.login.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LoginResponseDto {
	String accessToken;
	long expired_in;
}
