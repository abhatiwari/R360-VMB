package com.r360.tools.vmb.service;

import java.util.HashMap;
import java.util.List;

import org.springframework.transaction.annotation.Transactional;

import com.r360.tools.vmb.model.Message;
import com.r360.tools.vmb.model.ThreadStatus;

@Transactional
public interface ThreadStatusService {
	ThreadStatus save(ThreadStatus object);	
	
	public Message createNewThread(Message message);
	
	public HashMap<String, List<Message>> getThreadByVendorId(String vendorId);
	public HashMap<String, List<Message>> getThreadByAgentId(String agentId) ;
	public Message responseToThread(Message message, String threadStatus);
	
}
