package com.r360.tools.mockserver.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.r360.tools.mockserver.model.Response;
import com.r360.tools.mockserver.repository.mongo.ResponseRepository;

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
		// System.out.println("List size : " + list.size());
		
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

}