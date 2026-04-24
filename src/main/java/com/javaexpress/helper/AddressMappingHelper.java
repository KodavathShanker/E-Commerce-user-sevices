package com.javaexpress.helper;

import org.springframework.beans.BeanUtils;

import com.javaexpress.dto.AddressDto;
import com.javaexpress.dto.UserDto;
import com.javaexpress.model.Address;
import com.javaexpress.model.User;

public interface AddressMappingHelper {

	//convert dto to object and object to dto
	
	public static AddressDto map(Address address) {  // db to object response
		AddressDto addressDto = new AddressDto();
		BeanUtils.copyProperties(address, addressDto);
		
		UserDto  userDto = new UserDto();
		BeanUtils.copyProperties(address.getUser(), userDto);
		
		addressDto.setUserDto(userDto);
		return addressDto;
	}
	public static Address map(AddressDto addressDto) {  // object to db request
		// u want to save the record into db
		Address address = new Address();
		BeanUtils.copyProperties(addressDto, address);   //source and object destination
		
		
		// whenever inserting the address i want to send the user info aswell. inside address i have user detail for operation purpose use getUser()
		User user = new User();
		BeanUtils.copyProperties(address.getUser(), user);
		
		address.setUser(user);
		return address;	
	}
}
