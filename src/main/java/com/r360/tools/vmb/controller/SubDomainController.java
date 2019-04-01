package com.r360.tools.mockserver.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.r360.tools.mockserver.model.Subdomain;
import com.r360.tools.mockserver.service.SubDomainService;
import com.r360.tools.mockserver.service.UserService;

@RestController
public class SubDomainController {

	@Autowired
	SubDomainService subDomainService;

	@Autowired
	UserService userService;


	@GetMapping(path = "users/{user-id}/sub-domain")
	public ResponseEntity<List<Subdomain>> getSubDomains(@PathVariable("user-id") String userId) {
		return new ResponseEntity<>(subDomainService.findAll(userId), HttpStatus.OK);
	}

	
	@PostMapping(path = "users/{user-id}/sub-domain")
	public ResponseEntity<Subdomain> createSubDomain(@PathVariable("user-id") String userId, @RequestBody Subdomain subdomain) {
		return new ResponseEntity<Subdomain>(subDomainService.save(userId, subdomain), HttpStatus.OK);
	}

	@GetMapping(path = "sub-domain/{sub-domain-id}")
	public ResponseEntity<Subdomain> updateArticle(@PathVariable("sub-domain-id") String id) {
		return new ResponseEntity<Subdomain>(subDomainService.findById(id), HttpStatus.OK);
	}

	@DeleteMapping(path = "sub-domain/{sub-domain-id}")
	public ResponseEntity<Subdomain> deleteArticleById(@PathVariable("sub-domain-id") String id) {
		subDomainService.delete(id);
		return new ResponseEntity<>(HttpStatus.OK);
	}

	

}
