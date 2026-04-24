package com.javaexpress.dto;
//http request and response created this one.

import java.util.Set;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;
import com.fasterxml.jackson.annotation.JsonProperty;


import lombok.Builder;

@Builder
public class UserDto {

	// donot want to any database part here like @Id kind ...
	private Integer userId;
	private String firstName;
	private String lastName;
	private String email;
	private String phone;
	
	@JsonProperty("credential")
	@JsonInclude(value=Include.NON_NULL)  // this value should not be null. or we can use @NotNUll
	private CredentialDto credentialDto;  //match this variable credential to this field use @JsonProperty

	public Set<AddressDto> getAddressDtos() {
		return addressDtos;
	}

	public void setAddressDtos(Set<AddressDto> addressDtos) {
		this.addressDtos = addressDtos;
	}

	private Set<AddressDto> addressDtos;
	
	public UserDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	

	public UserDto(Integer userId, String firstName, String lastName, String email, String phone,
			CredentialDto credentialDto, Set<AddressDto> addressDtos) {
		super();
		this.userId = userId;
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
		this.phone = phone;
		this.credentialDto = credentialDto;
		this.addressDtos = addressDtos;
	}

	public Integer getUserId() {
		return userId;
	}

	public void setUserId(Integer userId) {
		this.userId = userId;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public CredentialDto getCredentialDto() {
		return credentialDto;
	}

	public void setCredentialDto(CredentialDto credentialDto) {
		this.credentialDto = credentialDto;
	}
	
	
	
}
