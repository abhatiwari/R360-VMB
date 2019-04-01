package com.r360.tools.vmb.service;

import java.util.List;

import com.r360.tools.vmb.model.Message;


public interface ResponseService {

	public Message save(Message response); 

	public  List<Message> findByThreadId(String threadId); 
	
}
