package com.javaexpress.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.javaexpress.model.Credential;


@Repository
public interface CredentialRepository extends JpaRepository<Credential, Integer>{
	
//	DSL methods to perform the activity. domain specific language.
	//generate the query based on the mthod name.
	//input -> string username 
	//output is credential object , may present may not present. so use Optional in java8
	//imagine userName not unique in db use Optional List of credentials object. 


	

	Optional<Credential> findByUsername(String username);
}
