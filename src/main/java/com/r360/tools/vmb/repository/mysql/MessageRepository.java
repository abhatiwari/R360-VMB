package com.r360.tools.vmb.repository.mysql;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.r360.tools.vmb.model.Message;

@Repository
public class MessageRepository
{
	
	@Autowired
    JdbcTemplate jdbcTemplate;
	
	/*public List<Message> findAllByThreadIdOrderBySentTimestampDesc(String threadId) {
	    return jdbcTemplate.queryForObject("select * from student where id=?", new Object[] {
	            id
	        },
	        new BeanPropertyRowMapper List< Message > (Message.class));
	}*/
	
	public List <Message> findAllByThreadIdOrderBySentTimestampDesc(String threadId) {
	    return jdbcTemplate.query("select message_id, direction, message_body, order_no, read_status, read_timestamp, " + 
	    		"sending_user_id, sent_timestamp, subject, thread_id, vendor_id " + 
	    		"from vendor_message_board where thread_id=? order by sent_timestamp desc", new Object[] {threadId}, new MessageRowMapper());
	}
	
	
	//List<Message> findAllByThreadIdOrderBySentTimestampDesc(String threadId);
	
	//Message findFirst1ByThreadIdOrderBySentTimestampDesc(String threadId);
	
	/*public Message findFirst1ByThreadIdOrderBySentTimestampDesc(String id) {
	    return jdbcTemplate.queryForObject("select message_id, direction, message_body, order_no, read_status, read_timestamp, " + 
	    		"sending_user_id, sent_timestamp, subject, thread_id, vendor_id " + 
	    		"from vendor_message_board where thread_id=? order by sent_timestamp desc", new Object[] {
	            id
	        },
	        new BeanPropertyRowMapper < Message > (Message.class));
	}*/
	
	public Message findById(Long id) {
	    return jdbcTemplate.queryForObject("select * from vendor_message_board where message_id=?", new Object[] {
	            id
	        },
	        new BeanPropertyRowMapper < Message > (Message.class));
	}
	
	
	public Message save(Message message) {
		if(message.getMessageId()== null) {
			long msgId = insert(message);
			message.setMessageId(msgId);
			
		}
		else {
			update(message);
		}
		
		return message;
	}
	

	
	public long insert(Message message) {
	    return jdbcTemplate.update("insert into vendor_message_board (direction, message_body, order_no, " + 
	    		"read_status, read_timestamp, sending_user_id, sent_timestamp, subject, thread_id, vendor_id) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)",
	        new Object[] {
	            message.getDirection(), message.getMessageBody(), message.getOrderNo(), message.getReadStatus(), message.getReadTimestamp(), message.getSendingUserId(), 
	            Timestamp.from(Instant.now()), message.getSubject(), message.getThreadId(), message.getVendorId()
	        });
	}
	
	public long update(Message message) {
	    return jdbcTemplate.update("update vendor_message_board " + " set direction = ?, message_body = ?, order_no = ?, "
	    		+ "read_status = ?, read_timestamp = ?, sending_user_id = ?, sent_timestamp = ?, subject = ?, "
	    		+ "thread_id = ?,  vendor_id = ? " + " where message_id = ?",
	    		new Object[] {
	    	            message.getDirection(), message.getMessageBody(), message.getOrderNo(), message.getReadStatus(), Timestamp.from(Instant.now()), 
	    	            message.getSendingUserId(), message.getSentTimestamp(), message.getSubject(), message.getThreadId(), message.getVendorId(), message.getMessageId()
	    	        });
	}
}
