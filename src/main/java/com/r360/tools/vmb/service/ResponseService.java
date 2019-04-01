package com.r360.tools.mockserver.service;

import java.util.List;
import com.r360.tools.mockserver.model.Response;

public interface ResponseService {

	public List<Response> saveAll(List<Response> responses);
		
	public Response save(Response response); 

	public Response findById(String id); 
	
	public void deleteAll(List<Response> responses);

	public void delete(String id);

	public List<Response> findAll(String endpointId);
	
	public Response activate(String endpointId, String responseId);

}
