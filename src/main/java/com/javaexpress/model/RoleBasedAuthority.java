package com.javaexpress.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum RoleBasedAuthority {

	ROLE_USER(),
	ROLE_ADMIN();
	
	private final String role = "";

	public String getRole() {
		return role;
	}

	
	
	

	
	
	
	
	
	
}
