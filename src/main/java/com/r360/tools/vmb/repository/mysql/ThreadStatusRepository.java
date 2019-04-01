package com.r360.tools.vmb.repository.mysql;

import java.sql.Timestamp;
import java.time.Instant;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.r360.tools.vmb.model.Message;
import com.r360.tools.vmb.model.ThreadStatus;

@Repository
public class ThreadStatusRepository {
	
	@Autowired
    JdbcTemplate jdbcTemplate;
	
	
	
	//select id, create_timestamp, 	last_update_timestamp, thread_id, thread_status from thread_status where id in (select max(id) from thread_status  where thread_id='1af96843-ec93-4cd7-b451-c5c8498d7f87')
	//@Query("select ths from ThreadStatus ths where ths.id in (select max(th.id) from ThreadStatus th where th.threadId=?1)")
	//ThreadStatus getLatestThreadStatus(String threadId);
	
	public ThreadStatus getLatestThreadStatus(String threadId) {
	    return jdbcTemplate.queryForObject("select id, create_timestamp, last_update_timestamp, thread_id, thread_status from thread_status where id in (select max(id) from thread_status  where thread_id=?)", new Object[] {threadId}, new BeanPropertyRowMapper < ThreadStatus > (ThreadStatus.class));
	}
		
	
	// select * from vendor_message_board where message_id in (select max(message_id) from vendor_message_board where vendor_id = 'vendor1' group by thread_id order by sent_timestamp desc)
	//@Query("select msg from Message msg where msg.messageId in (select max(message.messageId) from Message message where message.vendorId = ?1 group by message.threadId order by message.sentTimestamp desc)")
//	List<Message> getLatestMessage(String vendorId);
	
	public List <Message> getLatestMessage(String vendorId) {
	    return jdbcTemplate.query("select * from vendor_message_board where message_id in (select max(message_id) from vendor_message_board where vendor_id =? group by thread_id order by sent_timestamp desc)", new Object[] {vendorId}, new MessageRowMapper());
	}
		
	//select * from vendor_message_board where message_id in (select max(message_id) from vendor_message_board group by thread_id order by sent_timestamp desc)
//	@Query("select msg from Message msg where msg.messageId in (select max(message.messageId) from Message message group by message.threadId order by message.sentTimestamp desc)")
//	List<Message> getLatestAgentMessage(String agentId);
	
	public List <Message> getLatestAgentMessage(String agentId) {
	    return jdbcTemplate.query("select * from vendor_message_board where message_id in (select max(message_id) from vendor_message_board group by thread_id order by sent_timestamp desc)", new MessageRowMapper());
	}

	
	
	public Message findById(Long id) {
	    return jdbcTemplate.queryForObject("select * from thread_status where id=?", new Object[] {
	            id
	        },
	        new BeanPropertyRowMapper < Message > (Message.class));
	}
	
	
	public ThreadStatus save(ThreadStatus threadStatus) {
		
		System.out.println("threadStatus :  : : : : : " + threadStatus.getId());
		
		if(threadStatus.getId()== null) {
			long msgId = insert(threadStatus);
			threadStatus.setId(msgId);
			
		}
		else {
			update(threadStatus);
		}
		
		return threadStatus;
	}
	

	
	public long insert(ThreadStatus threadStatus) {
	    return jdbcTemplate.update("insert into thread_status (create_timestamp, last_update_timestamp, thread_id, thread_status" + 
	    		") values (?, ?, ?, ?)",
	        new Object[] {Timestamp.from(Instant.now()), Timestamp.from(Instant.now()), threadStatus.getThreadId(), threadStatus.getThreadStatus()});
	}
	
	public long update(ThreadStatus threadStatus) {
	    return jdbcTemplate.update("update vendor_message_board " + " set create_timestamp = ?, last_update_timestamp = ?, thread_id = ?, "
	    		+ "thread_status = ? " + " where id = ?",
	    		new Object[] {
	    				threadStatus.getCreateTimestamp(), Timestamp.from(Instant.now()), threadStatus.getThreadId(), threadStatus.getThreadStatus(), threadStatus.getId()});
	}

}
