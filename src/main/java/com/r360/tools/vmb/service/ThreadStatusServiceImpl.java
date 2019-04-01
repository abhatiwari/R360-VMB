package com.r360.tools.vmb.service;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.r360.tools.vmb.model.Message;
import com.r360.tools.vmb.model.ThreadStatus;
import com.r360.tools.vmb.repository.mysql.MessageRepository;
import com.r360.tools.vmb.repository.mysql.ThreadStatusRepository;
import com.r360.tools.vmb.utility.EmailController;
import com.r360.tools.vmb.utility.EnumImple;

@Service
public class ThreadStatusServiceImpl implements ThreadStatusService{
	
	@Autowired
	ThreadStatusRepository threadStatusRepository;
	
	@Autowired
	MessageRepository msgRepository;
	
	@Autowired
	EmailController emailObj;
	
	//@Transactional(rollbackFor = Exception.class)
	public ThreadStatus save(ThreadStatus status)
	{
		ThreadStatus stat=threadStatusRepository.save(status);
		return stat;
	}
	
	
	
	@Transactional(rollbackFor = Exception.class)
	public Message createNewThread(Message message)
	{		
		try {		
		ThreadStatus threadObj =new ThreadStatus();
		UUID uuid = UUID.randomUUID();
		threadObj.setThreadStatus(EnumImple.EnumThreadStatus.OPEN.toString());
		threadObj.setThreadId(""+uuid);
        threadObj=save(threadObj);
                
        if(threadObj.getId()!=null)
        {
        	message.setDirection(EnumImple.EnumThreadStatus.BANK_TO_VENDOR.toString());
            message.setReadStatus(EnumImple.EnumThreadStatus.PENDING.toString());
            message.setThreadId(threadObj.getThreadId());
        	Message msg = msgRepository.save(message);
        	
        	if(msg.getMessageId()!=null)
        	{
        		emailObj.sendEmail(message.getSubject().toString(),message.getOrderNo(),message.getMessageBody(), threadObj.getThreadStatus());
        	}
        	return msg;
        }
        	
		} catch (Exception e) {
			System.out.println(e.getMessage());
			return null;
		}
		return null;
	}

	
/*	@Transactional(rollbackFor = Exception.class)
	public Message createNewThread(Wrapped wrapped)
	{
		try {
		
		ThreadStatus threadObj = wrapped.getThread();
		threadObj.setThreadStatus(ThreadStatusEnum.OPEN.toString());
		//threadObj.setVendorId(vendorId);
		Message message = wrapped.getMessage();
		
        threadObj=save(threadObj);        
        
        if(threadObj.getThreadId()!=null)
        {
        	 message.setDirection(ThreadStatusEnum.BANK_TO_VENDOR.toString());
             message.setReadStatus(ThreadStatusEnum.PENDING.toString());
        	message.setThreadId(threadObj);        	
        	//return new ResponseEntity<>(messageService.save(message), HttpStatus.OK);
        	Message msg = msgRepository.save(message);
        	if(msg==null) {
        		throw new Exception("Message not saved");
        	}
        	return msg;
        	
        }
        	
		} catch (Exception e) {
			return null;
		}
        
		return null;
	}
*/

	/*@Override
	public List<ThreadStatus> getThreadByVendorId(String vendorId, String status) {
		
		List<ThreadStatus> list = threadStatusRepository.findByVendorIdAndThreadStatus(vendorId, status);
				
		for(ThreadStatus thStatus : list) {
			
			Message msg = msgRepository.findFirst1ByThreadIdThreadIdOrderBySentTimestampDesc(thStatus.getThreadId());
			thStatus.setLatestMessage(msg.getMessageBody());
		}
		
		return list;
	}*/
	
	
	@Override
	public HashMap<String, List<Message>> getThreadByVendorId(String vendorId) {
		
		
		HashMap<String, List<Message>> map = new HashMap<String, List<Message>>();
	
		List<Message> msgs = threadStatusRepository.getLatestMessage(vendorId);
		
		System.out.println("msgs lists size : " + msgs.size());
				
		for(Message msg : msgs) {
			System.out.println("msg.getThreadId() ::: " + msg.getThreadId());
			ThreadStatus thStat = threadStatusRepository.getLatestThreadStatus(msg.getThreadId());
			
			System.out.println("threadStat : " + thStat.getThreadStatus());
						
			List<Message> list = map.get(thStat.getThreadStatus());
			if(list==null) {
				list = new ArrayList<>();
			}
			
			list.add(msg);
			map.put(thStat.getThreadStatus(), list);
		}
		
		return map;
	}
	
	@Transactional(rollbackFor = Exception.class)
	public Message responseToThread(Message message, String threadStatus)
	{
		try {		
		ThreadStatus threadObj =new ThreadStatus();
		threadObj.setThreadStatus(threadStatus);
		threadObj.setThreadId(message.getThreadId());
		threadObj.setCreateTimestamp(Timestamp.from(Instant.now()));
		System.out.println("resp to thread :;:: ::: " + threadObj);
        threadObj=save(threadObj);
                
        if(threadObj.getId()!=null)
        {

        	message.setThreadId(threadObj.getThreadId());
        	System.out.println("message " + message);
        	Message msg = msgRepository.save(message);
        
        	if(msg.getMessageId()!=null)
        	{
        		emailObj.sendEmail(message.getSubject().toString(),message.getOrderNo(),message.getMessageBody(), threadStatus);
        	}
        	return msg;
        	
        }
        	
		} catch (Exception e) {
			return null;
		}
		return null;
	}

	
	@Override
	public HashMap<String, List<Message>> getThreadByAgentId(String agentId) {
		
		
		HashMap<String, List<Message>> map = new HashMap<String, List<Message>>();
	
		List<Message> msgs = threadStatusRepository.getLatestAgentMessage(agentId);
		
		System.out.println("msgs lists size : " + msgs.size());
				
		for(Message msg : msgs) {
			System.out.println("msg.getThreadId() ::: " + msg.getThreadId());
			ThreadStatus thStat = threadStatusRepository.getLatestThreadStatus(msg.getThreadId());
			
			System.out.println("threadStat : " + thStat.getThreadStatus());
						
			List<Message> list = map.get(thStat.getThreadStatus());
			if(list==null) {
				list = new ArrayList<>();
			}
			
			list.add(msg);
			map.put(thStat.getThreadStatus(), list);
		}
		
		return map;
	}

}
