package com.r360.tools.vmb.service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.r360.tools.vmb.model.Message;
import com.r360.tools.vmb.repository.mysql.MessageRepository;

@Service
public class ResponseServiceImpl implements ResponseService {

	@Autowired
	MessageRepository messageRepository;
	
	public Message save(Message response){
		return messageRepository.save(response);
	}

	public List<Message> findByThreadId(String threadId) {
		
		return messageRepository.findAllByThreadIdOrderBySentTimestampDesc(threadId);
	}
}