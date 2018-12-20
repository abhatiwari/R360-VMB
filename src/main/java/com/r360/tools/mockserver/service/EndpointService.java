package com.r360.tools.mockserver.service;

import java.util.List;

import com.r360.tools.mockserver.model.Endpoint;

public interface EndpointService {
	
/* **********Project Endpoint********** */
	

	Endpoint saveEndpoint(Endpoint projectEndpoint);
	public List<Endpoint> findAll(Long projectId);
	public void delete(Long id);


}
