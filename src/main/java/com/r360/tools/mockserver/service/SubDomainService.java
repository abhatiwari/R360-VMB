package com.r360.tools.mockserver.service;

import java.util.List;

import com.r360.tools.mockserver.model.Subdomain;

public interface SubDomainService {
	
	List<Subdomain> findAll(String userId);
	
	Subdomain save(String userId, Subdomain subDomain);
	
	Subdomain findById(String id);
	
	void delete(String id);

}
