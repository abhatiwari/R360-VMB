package com.r360.tools.vmb.service;

import org.springframework.transaction.annotation.Transactional;

import com.r360.tools.vmb.model.Message;

@Transactional
public interface MessageService {
	Message save(Message message);
	Message findById(Long id);
}
