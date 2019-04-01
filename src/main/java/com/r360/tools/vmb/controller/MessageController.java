package com.r360.tools.vmb.controller;

import java.sql.Timestamp;
import java.time.Instant;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.r360.tools.vmb.model.Message;
import com.r360.tools.vmb.service.MessageService;
import com.r360.tools.vmb.service.ThreadStatusService;
import com.r360.tools.vmb.utility.EnumImple;


@RestController
public class MessageController {
	
	@Autowired
	MessageService messageService;
	
	@Autowired
	ThreadStatusService threadService;
	
	@Transactional(rollbackForClassName={"Exception"})
	@PostMapping(path = "message/{sending-User-Id}")
	public ResponseEntity<Message> saveMessage(@PathVariable("sending-User-Id") String sendingUserId, @RequestBody Message message)
	{
		Message msg = threadService.createNewThread(message);
		
	   if(msg==null) {
		   return new ResponseEntity<>(HttpStatus.EXPECTATION_FAILED);        	
	   }
	   else {
		   return new ResponseEntity<>(msg, HttpStatus.OK);
	   }
	}
	
	@Transactional(rollbackForClassName={"Exception"})
	@PutMapping(path = "message/mark-read/{message-id}")
	public ResponseEntity<Message> saveMessage(@PathVariable("message-id") String messageId)
	{
		Message message = messageService.findById(Long.parseLong(messageId));
		
		message.setReadStatus(EnumImple.EnumThreadStatus.VIEWED.toString());
		Instant instant = Instant.now();
		message.setReadTimestamp(Timestamp.from(instant));
		Message msg = messageService.save(message);
	   if(msg==null) {
		   return new ResponseEntity<>(HttpStatus.EXPECTATION_FAILED);        	
	   }
	   else {
		   return new ResponseEntity<>(msg, HttpStatus.OK);
	   }
	}
}
