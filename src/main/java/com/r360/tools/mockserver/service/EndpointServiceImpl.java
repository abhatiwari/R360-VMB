package com.r360.tools.mockserver.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.r360.tools.mockserver.model.Endpoint;
import com.r360.tools.mockserver.repository.mysql.EndpointRepository;

@Service
public class EndpointServiceImpl implements EndpointService {
	
	
	@Autowired
	EndpointRepository endpointRepository;
	
	
	/* **********Project Endpoint********** */
	
	public Endpoint saveEndpoint(Endpoint endpoint){
		return endpointRepository.save(endpoint);
	}
	
	@Override
	public List<Endpoint> findAll(Long projectId)
	{
		return endpointRepository.findByProjectId(projectId);
	}
	
	public void delete(Long id) {
		endpointRepository.deleteById(id);
	}

}
