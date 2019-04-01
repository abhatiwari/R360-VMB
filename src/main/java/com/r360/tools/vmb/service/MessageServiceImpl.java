package com.r360.tools.vmb.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.r360.tools.vmb.model.Message;
import com.r360.tools.vmb.repository.mysql.MessageRepository;

@Service
public class MessageServiceImpl implements MessageService{
	
	@Autowired
	MessageRepository messageRepository;
	
	@Transactional(rollbackFor = Exception.class)
	public Message save(Message message) {
		Message msg = messageRepository.save(message);
		return msg;
	}

	
	public Message findById(Long id) {
		return messageRepository.findById(id);
	}

}
