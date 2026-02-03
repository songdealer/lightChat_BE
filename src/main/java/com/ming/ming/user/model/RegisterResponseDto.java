package com.ming.ming.user.model;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RegisterResponseDto {
	String accessToken;
	long expired_in;
}
