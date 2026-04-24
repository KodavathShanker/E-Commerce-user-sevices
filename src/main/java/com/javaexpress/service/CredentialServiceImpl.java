package com.javaexpress.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.javaexpress.dto.CredentialDto;
import com.javaexpress.helper.CredentialMappingHelper;
import com.javaexpress.model.Credential;
import com.javaexpress.repository.CredentialRepository;

@Service  // not required or mandatory to create Service Interface bcz only one method is here.
public class CredentialServiceImpl {

	@Autowired
	private CredentialRepository credentialRepository;
	
	public CredentialDto findByUsername(String username) {
		Optional<Credential> optional = credentialRepository.findByUsername(username);
		
		if(optional.isPresent()) { // if username or record found in db perform this block.
			
			Credential dbCredential = optional.get();  // then apply CredentialMappingHelper Interface.
			return CredentialMappingHelper.map(dbCredential);
		}else {
			throw new RuntimeException("userName not found in db");
		}
	}
}
