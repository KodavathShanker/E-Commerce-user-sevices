package com.javaexpress.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.javaexpress.model.RoleBasedAuthority;

import lombok.Builder;

@Builder
public class CredentialDto {

	
		private Integer credntialId;
	
	
		private String username;
		private String password;
	
	
		private RoleBasedAuthority roleBasedAuthority;
		
		private Boolean isEnabled;
		private Boolean isAccountNonExpired;
		private Boolean isAccountNonLocked;
		private Boolean isCredentialsNonEnabled;
		
		//q: when u r fetching credntial info, can i fetch user info or not.  yes we can fetch. so use jsonProperty("user").
		@JsonProperty("user")
		private UserDto userDto;
		
		

		public CredentialDto() {
			super();
			// TODO Auto-generated constructor stub
		}

		public CredentialDto(Integer credntialId, String username, String password,
				RoleBasedAuthority roleBasedAuthority, Boolean isEnabled, Boolean isAccountNonExpired,
				Boolean isAccountNonLocked, Boolean isCredentialsNonEnabled, UserDto userDto) {
			super();
			this.credntialId = credntialId;
			this.username = username;
			this.password = password;
			this.roleBasedAuthority = roleBasedAuthority;
			this.isEnabled = isEnabled;
			this.isAccountNonExpired = isAccountNonExpired;
			this.isAccountNonLocked = isAccountNonLocked;
			this.isCredentialsNonEnabled = isCredentialsNonEnabled;
			this.userDto = userDto;
		}

		public Integer getCredntialId() {
			return credntialId;
		}

		public void setCredntialId(Integer credntialId) {
			this.credntialId = credntialId;
		}

		public String getUsername() {
			return username;
		}

		public void setUsername(String username) {
			this.username = username;
		}

		public String getPassword() {
			return password;
		}

		public void setPassword(String password) {
			this.password = password;
		}

		public RoleBasedAuthority getRoleBasedAuthority() {
			return roleBasedAuthority;
		}

		public void setRoleBasedAuthority(RoleBasedAuthority roleBasedAuthority) {
			this.roleBasedAuthority = roleBasedAuthority;
		}

		public Boolean getIsEnabled() {
			return isEnabled;
		}

		public void setIsEnabled(Boolean isEnabled) {
			this.isEnabled = isEnabled;
		}

		public Boolean getIsAccountNonExpired() {
			return isAccountNonExpired;
		}

		public void setIsAccountNonExpired(Boolean isAccountNonExpired) {
			this.isAccountNonExpired = isAccountNonExpired;
		}

		public Boolean getIsAccountNonLocked() {
			return isAccountNonLocked;
		}

		public void setIsAccountNonLocked(Boolean isAccountNonLocked) {
			this.isAccountNonLocked = isAccountNonLocked;
		}

		public Boolean getIsCredentialsNonEnabled() {
			return isCredentialsNonEnabled;
		}

		public void setIsCredentialsNonEnabled(Boolean isCredentialsNonEnabled) {
			this.isCredentialsNonEnabled = isCredentialsNonEnabled;
		}

		public UserDto getUserDto() {
			return userDto;
		}

		public void setUserDto(UserDto userDto) {
			this.userDto = userDto;
		}
		
		
		
		
		
		
		
		
	
}
