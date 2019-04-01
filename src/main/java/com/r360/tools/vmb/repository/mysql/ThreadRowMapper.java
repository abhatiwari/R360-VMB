package com.r360.tools.vmb.repository.mysql;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;

import com.r360.tools.vmb.model.ThreadStatus;

public class ThreadRowMapper implements RowMapper<ThreadStatus>{

	@Override
	public ThreadStatus mapRow(ResultSet rs, int rowNum) throws SQLException {
		
		ThreadStatus threadStatus = new ThreadStatus();
		 threadStatus.setId(rs.getLong("id"));
		 threadStatus.setThreadId(rs.getString("thread_id"));
		 threadStatus.setThreadStatus(rs.getString("thread_status"));
		 threadStatus.setCreateTimestamp(rs.getTimestamp("create_timestamp"));
		 threadStatus.setLastUpdateTimestamp(rs.getTimestamp("last_update_timestamp"));
		 
		 return threadStatus;
	}
	
}
