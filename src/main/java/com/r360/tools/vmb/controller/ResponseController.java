package com.r360.tools.vmb.controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.r360.tools.vmb.model.Message;
import com.r360.tools.vmb.service.MessageService;
import com.r360.tools.vmb.service.ResponseService;
import com.r360.tools.vmb.service.ThreadStatusService;

@RestController
public class ResponseController {

	@Autowired
	ResponseService responseService;

	@Autowired
	MessageService messageService;
	
	@Autowired
	ThreadStatusService threadService;
	
	@GetMapping(path = "findMessages/{thread_Id}")
	public ResponseEntity<List<Message>> findByThreadId(@PathVariable("thread_Id") String threadId) {
		return new ResponseEntity<List<Message>>(responseService.findByThreadId(threadId), HttpStatus.OK);
	}
	
	
	@Transactional(rollbackForClassName={"Exception"})
	@PostMapping(path = "responseMessage/{thread_Id}/{threadStatus}")
	public ResponseEntity<Message> responseMessage(@PathVariable("thread_Id") String threadId,
			@PathVariable("threadStatus") String threadStatus, @RequestBody Message message) 
	{
		Message msg = threadService.responseToThread(message,threadStatus);
		   
		   if(msg==null) {
			   return new ResponseEntity<>(HttpStatus.EXPECTATION_FAILED);        	
		   }
		   else {
			   return new ResponseEntity<>(msg, HttpStatus.OK);
		   }	
	}
}
