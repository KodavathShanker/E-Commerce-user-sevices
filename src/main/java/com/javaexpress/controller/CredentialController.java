package com.javaexpress.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.javaexpress.dto.CredentialDto;
import com.javaexpress.service.CredentialServiceImpl;

//Spring Data REST is a module , if you implement this module, the controller layer not required. 
@RestController
@RequestMapping("/api/credentials")
public class CredentialController {

	@Autowired
	private CredentialServiceImpl credentialServiceimpl;
	
	@GetMapping("username/{uname}")  // below matching name. and instead of username. in it is another approch.
	public ResponseEntity<CredentialDto> findByUsername(@PathVariable("name") String username) {
		CredentialDto result = credentialServiceimpl.findByUsername(username);
		return ResponseEntity.ok(result);
		
		// if i get internal server error, the user itself not provided in db here. insert record. first.
	}
	
}
