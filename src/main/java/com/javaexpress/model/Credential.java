package com.javaexpress.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.Builder;

@Entity
@Builder
public class Credential {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer credntialId;
	
	@Column(unique = true)
	private String username;
	private String password;
	
	// one user have multiple roles.
		@Enumerated(EnumType.STRING)
		@Column(name = "role")
		private RoleBasedAuthority roleBasedAuthority;
		
		private Boolean isEnabled;
		private Boolean isAccountNonExpired;
		private Boolean isAccountNonLocked;
		private Boolean isCredentialsNonEnabled;
		
		//this above credential mapped to User, mean each credential belongs to one user. mapped to user_id here
		@JsonIgnore
		@OneToOne(fetch = FetchType.LAZY)
		@JoinColumn(name = "user_id", nullable= false)
		private User user;
		
	
	public Credential(Integer credntialId, String username, String password, RoleBasedAuthority roleBasedAuthority,
			Boolean isEnabled, Boolean isAccountNonExpired, Boolean isAccountNonLocked, Boolean isCredentialsNonEnabled,
			User user) {
		super();
		this.credntialId = credntialId;
		this.username = username;
		this.password = password;
		this.roleBasedAuthority = roleBasedAuthority;
		this.isEnabled = isEnabled;
		this.isAccountNonExpired = isAccountNonExpired;
		this.isAccountNonLocked = isAccountNonLocked;
		this.isCredentialsNonEnabled = isCredentialsNonEnabled;
		this.user = user;
	}
	public User getUser() {
		return user;
	}
	public void setUser(User user) {
		this.user = user;
	}
	
	
	public Credential() {
		super();
		// TODO Auto-generated constructor stub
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
	
}
