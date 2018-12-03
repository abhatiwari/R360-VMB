package com.r360.tools.mockserver.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.r360.tools.mockserver.model.Subdomain;
import com.r360.tools.mockserver.model.User;
import com.r360.tools.mockserver.repository.mysql.SubDomainRepository;
import com.r360.tools.mockserver.repository.mysql.UserRepository;

@Service
public class SubDomainServiceImpl implements SubDomainService {
	
	
	@Autowired
	SubDomainRepository subdomainRepository;
	
	@Autowired
	UserRepository userRepository;
	
	public List<Subdomain> findAll(String userId) {
		return subdomainRepository.findByUserPhone(userId);
	}
	
	public Subdomain save(String userId, Subdomain subDomain) {
		User user = userRepository.findByPhone(userId);
		subDomain.setUser(user);
		
		
		
		
		
		return subdomainRepository.save(subDomain);
	}
	
	public Subdomain findById(String id) {
		return subdomainRepository.findById(id).orElse(null);
	}
	
	public void delete(String id) {
		 subdomainRepository.deleteById(id);
	}


}
