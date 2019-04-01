package com.r360.tools.vmb.repository.mysql;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.r360.tools.vmb.model.Message;

public class MessageRowMapper implements RowMapper<Message>{

	@Override
	public Message mapRow(ResultSet rs, int rowNum) throws SQLException {
		 Message message = new Message();
		 message.setMessageId(rs.getLong("message_id"));
		 message.setDirection(rs.getString("direction"));
		 message.setMessageBody(rs.getString("message_body"));
		 message.setOrderNo(rs.getString("order_no"));
		 message.setReadStatus(rs.getString("read_status"));
		 message.setReadTimestamp(rs.getTimestamp("read_timestamp"));
		 message.setSendingUserId(rs.getString("sending_user_id"));
		 message.setSentTimestamp(rs.getTimestamp("sent_timestamp"));
		 message.setSubject(rs.getString("subject"));
		 message.setThreadId(rs.getString("thread_id"));
		 message.setVendorId(rs.getString("vendor_id"));
		 
		 return message;
	}
	
	
	
	

}
