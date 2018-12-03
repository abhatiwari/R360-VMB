package com.r360.tools.mockserver.rest;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.r360.tools.mockserver.rest.Response;

public interface ResponseRepository extends MongoRepository<Response, String> {

    public List<Response> findByEndpointId(String endpointId);
   
    
    public Response findByEndpointIdAndActive(String endpointId, Boolean active);

    
}
