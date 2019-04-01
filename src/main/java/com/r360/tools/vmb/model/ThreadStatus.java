package com.r360.tools.vmb.model;

import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

/**
 * @author Abha
 *
 */

@Entity
@Table(name = "THREAD_STATUS")

public class ThreadStatus {
	
	private static final long serialVersionUID = -4616684294517893170L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="ID")
	Long id;
	
	@Column(name="THREAD_ID")
	String threadId;
	
	@Column(name = "THREAD_STATUS")
	String threadStatus;
	
	@Column(name = "CREATE_TIMESTAMP", updatable=false)
	@CreationTimestamp
	Timestamp createTimestamp;
	
	@Column(name = "LAST_UPDATE_TIMESTAMP")
	@UpdateTimestamp
	Timestamp lastUpdateTimestamp;
	
	transient String latestMessage;

	
/* ************************* Start Getter/Setter**************************** */ 
	
	

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getThreadId() {
		return threadId;
	}

	public void setThreadId(String threadId) {
		this.threadId = threadId;
	}

	public String getThreadStatus() {
		return threadStatus;
	}

	public void setThreadStatus(String threadStatus) {
		this.threadStatus = threadStatus;
	}

	public Timestamp getCreateTimestamp() {
		return createTimestamp;
	}

	public void setCreateTimestamp(Timestamp createTimestamp) {
		this.createTimestamp = createTimestamp;
	}

	public Timestamp getLastUpdateTimestamp() {
		return lastUpdateTimestamp;
	}

	public void setLastUpdateTimestamp(Timestamp lastUpdateTimestamp) {
		this.lastUpdateTimestamp = lastUpdateTimestamp;
	}


	public String getLatestMessage() {
		return latestMessage;
	}

	public void setLatestMessage(String latestMessage) {
		this.latestMessage = latestMessage;
	}

	@Override
	public String toString() {
		
		return "ThreadId : "  + this.getThreadId() + ", ThreadStatus : " + this.getThreadStatus();
	}
	
}
