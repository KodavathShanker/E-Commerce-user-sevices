package com.javaexpress.helper;

import org.springframework.beans.BeanUtils;

import com.javaexpress.dto.CredentialDto;
import com.javaexpress.dto.UserDto;
import com.javaexpress.model.Credential;
import com.javaexpress.model.User;

// there are how many helper interfaces need to create, User, Address, Credential Helper interfaces used for mapping. for all operations.

public interface UserMappingHelper {
	// this static method we can call using interface UserMappingHelper.
	//how to copy the data from userDto to User object. // this below map one is requested.
	public static User map(UserDto userDto) { // onetomap conversion between user to UserDto and UserDto to user this method helpfull.
		User user = new User();
//		user.setEmail(userDto.getEmail()); //how to copy the data from userDto to User object. if you have 100 variable it is time taken process.
		//so spring is giving one of the utility class  that is BeanUtils. from source(userDto) to Destination(user).
		if(userDto.getCredentialDto() != null) { // handling null point exception approch
		BeanUtils.copyProperties(userDto, user);
		
		
		//same as credential like, becuase user mapping credential observe there.
		Credential credential = new Credential();
		BeanUtils.copyProperties(userDto.getCredentialDto(), credential);
		
		//Bi directional setting credential. mandatory attributes here. 
		credential.setUser(user);
		user.setCredential(credential);
	}
		return user;
	}
	
	
	public static UserDto map(User user) {  // Response
		if(user == null) {
			return null;
		}
		UserDto userDto = new UserDto();
		BeanUtils.copyProperties(user,userDto);
		
		if(user.getCredential() != null) {
			CredentialDto credentialDto = new CredentialDto();
			//user.getCredential() it is source,  the credentialDto is destination
			BeanUtils.copyProperties(user.getCredential(), credentialDto);
			userDto.setCredentialDto(credentialDto);
		}
		return userDto;
	}

}
