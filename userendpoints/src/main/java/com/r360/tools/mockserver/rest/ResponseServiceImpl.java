package com.r360.tools.mockserver.rest;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.r360.tools.mockserver.rest.Response;
import com.r360.tools.mockserver.rest.ResponseRepository;

@Service
public class ResponseServiceImpl implements ResponseService {

	@Autowired
	ResponseRepository responseRepository;

	
	public List<Response> saveAll(List<Response> responses){
		return responseRepository.saveAll(responses);
	}
	
	public Response save(Response response){
		return responseRepository.save(response);
	}

	public Response findById(String id) {
		return responseRepository.findById(id).orElse(null);
	}

	public void delete(String id) {
		responseRepository.deleteById(id);
	}

	public List<Response> findAll(String endpointId) {
		return responseRepository.findByEndpointId(endpointId);
	}
	
	public void deleteAll(List<Response> responses) {
		responseRepository.deleteAll(responses);
	}


	public Response activate(String endpointId, String responseId) {
		
		Response response = null;
		List<Response> list = responseRepository.findByEndpointId(endpointId);
		
		for(Response res : list) {
			if(res.getId().equals(responseId)) {
				res.setActive(true);
				response = res;
			}
			else {
				res.setActive(false);
			}
		}
		
		responseRepository.saveAll(list);
		
		return response;
		
	}
	
	public Response findActiveResponse(String endpointId, Boolean active) {
		
		return responseRepository.findByEndpointIdAndActive(endpointId, active);
		
	}


}