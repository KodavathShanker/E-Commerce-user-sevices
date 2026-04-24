package com.javaexpress.service;

import com.javaexpress.dto.AddressDto;

public interface AddressService {

	AddressDto save(AddressDto addressto);
	AddressDto findById(Integer addressId);
}
