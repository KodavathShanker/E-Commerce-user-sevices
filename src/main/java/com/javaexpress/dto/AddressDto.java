package com.javaexpress.dto;

import com.fasterxml.jackson.annotation.JsonProperty;



import lombok.Builder;

@Builder
public class AddressDto {

	private Integer addressId;
	private String fullAdress;
	private String postalCode;
	private String city;
	
	//each address belong to a user, user_id is a foreign key(multi table relationship handle) here.

	@JsonProperty("user")
	private UserDto userDto;

	
	public AddressDto() {
		super();
		// TODO Auto-generated constructor stub
	}
	

	public AddressDto(Integer addressId, String fullAdress, String postalCode, String city, UserDto userDto) {
		super();
		this.addressId = addressId;
		this.fullAdress = fullAdress;
		this.postalCode = postalCode;
		this.city = city;
		this.userDto = userDto;
	}


	public Integer getAddressId() {
		return addressId;
	}

	public void setAddressId(Integer addressId) {
		this.addressId = addressId;
	}

	public String getFullAdress() {
		return fullAdress;
	}

	public void setFullAdress(String fullAdress) {
		this.fullAdress = fullAdress;
	}

	public String getPostalCode() {
		return postalCode;
	}

	public void setPostalCode(String postalCode) {
		this.postalCode = postalCode;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public UserDto getUserDto() {
		return userDto;
	}

	public void setUserDto(UserDto userDto) {
		this.userDto = userDto;
	}

	
}
