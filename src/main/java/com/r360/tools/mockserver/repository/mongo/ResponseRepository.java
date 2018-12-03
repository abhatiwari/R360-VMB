package com.r360.tools.mockserver.repository.mongo;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.r360.tools.mockserver.model.Response;

public interface ResponseRepository extends MongoRepository<Response, String> {

    public List<Response> findByEndpointId(String endpointId);
    
}
