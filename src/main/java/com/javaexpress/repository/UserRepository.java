package com.javaexpress.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import com.javaexpress.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, Integer>{
	
	//input -> username
	//output -> User
	// if you fetch user , i should get credential also right.
	//fetch the userdetails by username;
	// this is bidirectional relationship, fetch the data from userside and credentialside. but output is same.
	Optional<User> findByCredentialUsername(String username);
}
