package com.r360.tools.mockserver.controller;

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

import com.r360.tools.mockserver.model.Project;
import com.r360.tools.mockserver.model.User;
import com.r360.tools.mockserver.service.EndpointService;
import com.r360.tools.mockserver.service.ProjectService;
import com.r360.tools.mockserver.service.UserService;

@RestController
public class ProjectController {

	@Autowired
	ProjectService projectService;
	
	@Autowired
	EndpointService endpointService;
	

	@Autowired
	UserService userService; 

/* **********Project Creation********** */
	@GetMapping(path = "users/{user-id}/projects")
	public ResponseEntity<List<Project>> getComments(@PathVariable("user-id") String userId) {
		return new ResponseEntity<>(projectService.findAll(userId), HttpStatus.OK);
	}

	
	@PostMapping(path = "users/{user-id}/projects")
	public ResponseEntity<Project> createProject(@PathVariable("user-id") String userId, @RequestBody Project project) {
		User user = userService.findById(userId);
		System.out.println("user : " + user);
		project.setUser(user);
		return new ResponseEntity<Project>(projectService.save(project), HttpStatus.OK);
	}

	@PutMapping(path = "projects/{project-id}")
	public ResponseEntity<Project> updateArticle(@PathVariable("project-id") Long id, @RequestBody Project project) {
		return new ResponseEntity<>(projectService.save(project), HttpStatus.OK);
	}

	@DeleteMapping(path = "projects/{project-id}")
	public ResponseEntity<Project> deleteArticleById(@PathVariable("project-id") Long id) {
		projectService.delete(id);
		return new ResponseEntity<>(HttpStatus.OK);
	}
	
	/*@PostMapping(path = "deploy/{project-id}")
	public ResponseEntity<String> deploy(@PathVariable("project-id") Long id) {
		String msg = "";
		boolean result = false;
		
		try {
			 result = projectService.deployEndpoints(id);
		} catch (IOException e) {
			e.printStackTrace();
			msg = e.getMessage();
			return new ResponseEntity<>("{\"msg\":\""+msg+"\"}", HttpStatus.OK);
		}		
		
		if(result) {
			msg = "Project successfully deployed!!";
		}
		else {
			msg = "Project not deployed!!";
		}
		
		return new ResponseEntity<>("{\"msg\":\""+msg+"\"}", HttpStatus.OK);
	}*/

}
