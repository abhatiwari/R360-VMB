package com.r360.tools.mockserver.controller;

import java.io.File;
import java.io.IOException;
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

import com.r360.tools.mockserver.model.Endpoint;
import com.r360.tools.mockserver.model.Project;
import com.r360.tools.mockserver.model.Response;
import com.r360.tools.mockserver.service.EndpointService;
import com.r360.tools.mockserver.service.ProjectService;
import com.r360.tools.mockserver.service.ResponseService;

@RestController
public class EndpointController {
	
	
	@Autowired
	ProjectService projectService;
	
	@Autowired
	EndpointService endpointService;
	
	@Autowired
	ResponseService responseService;
	
	
	@PostMapping(path = "project/{project-id}/endpoint")
	public ResponseEntity<Endpoint> createProjectEndpoint(@PathVariable("project-id") Long projectId, @RequestBody Endpoint projectEndpoint) {
		Project project = projectService.findById(projectId);
		projectEndpoint.setProject(project);
		Endpoint endpoint = endpointService.saveEndpoint(projectEndpoint);
		try {
			endpointService.deployEndpoint(endpoint.getId(), project.getUser().getPhone());
		} catch (IOException e) {
			//e.printStackTrace();
			return new ResponseEntity<>(endpoint,HttpStatus.NOT_IMPLEMENTED);
		}
		return new ResponseEntity<>(endpoint,HttpStatus.OK);
	}
	
	@GetMapping(path = "project/{project-id}/endpoint")
	public ResponseEntity<List<Endpoint>> getComments(@PathVariable("project-id") Long projectId) {
		return new ResponseEntity<List<Endpoint>>(endpointService.findAll(projectId), HttpStatus.OK);
	}

	
	@PutMapping(path = "endpoints/{endpoint-id}")
	public ResponseEntity<Endpoint> updateEndpoint(@PathVariable("endpoint-id") String id, @RequestBody Endpoint endpoint) {
		return new ResponseEntity<>(endpointService.saveEndpoint(endpoint), HttpStatus.OK);
	}
	
	@DeleteMapping(path = "endpoints/{endpoint-id}")
	public ResponseEntity<Endpoint> deleteEndpointById(@PathVariable("endpoint-id") Long id) {
		List<Response> responses = responseService.findAll(""+id);
		responseService.deleteAll(responses);
		endpointService.delete(id);
		return new ResponseEntity<>(HttpStatus.OK);
	}

}
