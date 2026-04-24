package com.javaexpress.service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.javaexpress.dto.UserDto;
import com.javaexpress.helper.UserMappingHelper;
import com.javaexpress.model.User;
import com.javaexpress.repository.UserRepository;

// when you have repetation logic use a helper class to make this approach.
@Service
public class UserServiceImpl implements UserService{
	
	//this two functionalties common for all the methods
	//your  input is userDto convert into User Object.
	//from Db u get User object convert into UserDto. 
	
	@Autowired
	private UserRepository userRepository;
	
	@Override
	public UserDto save(UserDto userDto) {
	// map userDto from mappingHelper interface methods here then you will get user object.
		User user = UserMappingHelper.map(userDto);
		
		//from repository user you will get dbUser here
		User dbUser = userRepository.save(user);
		// again convert dbUser to UserDto is result.
		UserDto result = UserMappingHelper.map(dbUser);
		return result;
	}

	@Override
	public UserDto findById(Integer userId) {
	//use java8 concept here.
		// if data available in database i want convert it into map, :: java method reference to call map, if not found user throw eroor.
		
		return userRepository.findById(userId)
				.map(UserMappingHelper::map)
				.orElseThrow(() -> new RuntimeException("user not found in db"));
	}

	@Override
	public List<UserDto> findAll() {
	
		return userRepository.findAll().stream().sorted(Comparator.comparing(User::getUserId)).map(UserMappingHelper::map).collect(Collectors.toList());
	}

	@Override
	public UserDto update(Integer userId, UserDto userDto) {
	
		return null;
	}

	@Override
	public void deleteById(Integer userId) {
		
		
	}

	@Override
	public UserDto findByUsername(String username) {
		
		return null;
	}

}
