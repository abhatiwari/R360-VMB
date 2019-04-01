package com.r360.tools.vmb.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.r360.tools.vmb.model.Message;
import com.r360.tools.vmb.service.MessageService;
import com.r360.tools.vmb.service.ThreadStatusService;


@RestController
public class ThreadController {
	
	@Autowired
	MessageService messageService;
	
	@Autowired
	ThreadStatusService threadService;
	
	@GetMapping(path="/threads/{vendor-id}") 
	public ResponseEntity<Map<String, List<Message>>> getThreads(@PathVariable("vendor-id") String vendorId) {
		HashMap<String, List<Message>> respData = new HashMap<>();
		
		respData = threadService.getThreadByVendorId(vendorId);
		
		System.out.println("respData : " + respData);
		
	  	return new ResponseEntity<Map<String, List<Message>>>(respData, HttpStatus.OK);
	}

	
	@GetMapping(path="/agentthreads/{agent-id}") 
	public ResponseEntity<Map<String, List<Message>>> getAgentThreads(@PathVariable("agent-id") String agentId) {
		HashMap<String, List<Message>> respData = new HashMap<>();
		
		respData = threadService.getThreadByAgentId(agentId);
		
		System.out.println("respData : " + respData);
		
	  	return new ResponseEntity<Map<String, List<Message>>>(respData, HttpStatus.OK);
	}
}
