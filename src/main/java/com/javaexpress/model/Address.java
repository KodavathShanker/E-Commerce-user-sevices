package com.javaexpress.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Builder;

@Entity
@Builder
public class Address {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer addressId;
	private String fullAdress;
	private String postalCode;
	private String city;
	
	//each address belong to a user, user_id is a foreign key(multi table relationship handle) here.
	@ManyToOne
	@JoinColumn(name="user_id")
	private User user;

	// when u are using onetoMany and ManytoOne is called bidirectional relationship here.
//	when u fetch user info, u get address data and when u fetch address info u will get user data
//	how to avoid ambiguity error here.
	
	public Address() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Address(Integer addressId, String fullAdress, String postalCode, String city, User user) {
		super();
		this.addressId = addressId;
		this.fullAdress = fullAdress;
		this.postalCode = postalCode;
		this.city = city;
		this.user = user;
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

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}
	
	
}
