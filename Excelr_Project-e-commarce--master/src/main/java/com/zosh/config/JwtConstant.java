package com.zosh.config;

public class JwtConstant {
	
    public static final String SECRET_KEY = System.getenv().getOrDefault("JWT_SECRET", "local-dev-only-secret-change-me-0123456789");
	public static final String JWT_HEADER="Authorization";

}
