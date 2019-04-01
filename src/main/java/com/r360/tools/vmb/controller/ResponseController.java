package com.r360.tools.mockserver.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.r360.tools.mockserver.model.Project;
import com.r360.tools.mockserver.model.Response;
import com.r360.tools.mockserver.service.ResponseService;

@RestController
public class ResponseController {

	@Autowired
	ResponseService responseService;

	@GetMapping(path = "endpoints/{endpoint-id}/responses")
	public ResponseEntity<List<Response>> getResponses(@PathVariable("endpoint-id") String endpointId) {
		return new ResponseEntity<List<Response>>(responseService.findAll(endpointId), HttpStatus.OK);
	}
	
	@PostMapping(path = "endpoints/{endpoint-id}/responses")
	public ResponseEntity<List<Response>> createResponses(@PathVariable("endpoint-id") String endpointId, @RequestBody List<Response> responses) {
		return new ResponseEntity<List<Response>>(responseService.saveAll(responses), HttpStatus.OK);
	}

	@PutMapping(path = "endpoints/{endpoint-id}/responses")
	public ResponseEntity<List<Response>> updateResponses(@PathVariable("endpoint-id") String endpointId, @RequestBody List<Response> responses) {
		return new ResponseEntity<List<Response>>(responseService.saveAll(responses), HttpStatus.OK);
	}

	@DeleteMapping(path = "endpoints/{endpoint-id}/responses")
	public ResponseEntity<Project> deleteAll(@PathVariable("endpoint-id") String endpointId,  @RequestBody List<Response> responses) {
		responseService.deleteAll(responses);
		return new ResponseEntity<>(HttpStatus.OK);
	}

	@PutMapping(path = "endpoints/{endpoint-id}/responses/{response-id}/activate")
	public ResponseEntity<Response> updateResponse(@PathVariable("endpoint-id") String endpointId, @PathVariable("response-id") String responseId) {
		Response response  = responseService.activate(endpointId, responseId);
		//System.out.println("response:::: " + response);
		return new ResponseEntity<Response>( response, HttpStatus.OK);
	}
	
	@GetMapping(path = "responses/{response-id}")
	public ResponseEntity<Response> getResponse(@PathVariable("response-id") String responseId) {
		return new ResponseEntity<Response>(responseService.findById(responseId), HttpStatus.OK);
	}
	
	@PostMapping(path = "responses/create")
	public ResponseEntity<Response> createResponse(@RequestBody Response response) {
		return new ResponseEntity<Response>(responseService.save(response), HttpStatus.OK);
	}

	@PutMapping(path = "responses/{response-id}")
	public ResponseEntity<Response> updateResponse(@PathVariable("response-id") String endpointId, @RequestBody Response response) {
		return new ResponseEntity<Response>(responseService.save(response), HttpStatus.OK);
	}

	@DeleteMapping(path = "responses/{response-id}")
	public ResponseEntity<Response> deleteResponseById(@PathVariable("response-id") String responseId) {
		responseService.delete(responseId);
		return new ResponseEntity<>(HttpStatus.OK);
	}

	
}
