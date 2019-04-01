package com.r360.tools.vmb.model;

import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.CreationTimestamp;

/**
 * @author Abha
 *
 */

@Entity
@Table(name = "VENDOR_MESSAGE_BOARD")
public class Message {
	
	/**
	 *  Generated Serial  Version ID
	 */
	private static final long serialVersionUID = -4616684294517893170L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="MESSAGE_ID")
	Long messageId;

	@Column(name = "THREAD_ID", nullable=false)
	String threadId;
	
	@Column(name = "SENT_TIMESTAMP", updatable=false)
	@CreationTimestamp
	Timestamp sentTimestamp;
	
	
	@Column(name = "ORDER_NO", nullable=false)
	String orderNo;
	
	@Column(name = "SUBJECT", nullable=false)
	String subject;
	
	@Column(name = "MESSAGE_BODY", length = 500)
	String messageBody;
	
	@Column(name = "SENDING_USER_ID")
	String sendingUserId;
	
	@Column(name = "VENDOR_ID")
	String vendorId;
	
	@Column(name = "DIRECTION")
	String direction;
	
	@Column(name = "READ_STATUS")
	String readStatus;
	
	@Column(name = "READ_TIMESTAMP")
	Timestamp readTimestamp;

	transient private String status;

	
/* ************************* Start Getter/Setter**************************** */ 
	
	
	
	
	
	
	@Override
	public String toString() {
		
		return "Thread ID : "  + this.getThreadId() + "SendingUserId : " + this.getSendingUserId() + ", ReadStatus : " + this.getReadStatus() + ", Message :  " + 
				 this.getMessageBody();
	}


	public Long getMessageId() {
		return messageId;
	}


	public void setMessageId(Long messageId) {
		this.messageId = messageId;
	}


	public String getThreadId() {
		return threadId;
	}


	public void setThreadId(String threadId) {
		this.threadId = threadId;
	}


	public Timestamp getSentTimestamp() {
		return sentTimestamp;
	}


	public void setSentTimestamp(Timestamp sentTimestamp) {
		this.sentTimestamp = sentTimestamp;
	}


	public String getOrderNo() {
		return orderNo;
	}


	public void setOrderNo(String orderNo) {
		this.orderNo = orderNo;
	}


	public String getSubject() {
		return subject;
	}


	public void setSubject(String subject) {
		this.subject = subject;
	}


	public String getMessageBody() {
		return messageBody;
	}


	public void setMessageBody(String messageBody) {
		this.messageBody = messageBody;
	}


	public String getSendingUserId() {
		return sendingUserId;
	}


	public void setSendingUserId(String sendingUserId) {
		this.sendingUserId = sendingUserId;
	}


	public String getVendorId() {
		return vendorId;
	}


	public void setVendorId(String vendorId) {
		this.vendorId = vendorId;
	}


	public String getDirection() {
		return direction;
	}


	public void setDirection(String direction) {
		this.direction = direction;
	}


	public String getReadStatus() {
		return readStatus;
	}


	public void setReadStatus(String readStatus) {
		this.readStatus = readStatus;
	}


	public Timestamp getReadTimestamp() {
		return readTimestamp;
	}


	public void setReadTimestamp(Timestamp readTimestamp) {
		this.readTimestamp = readTimestamp;
	}


	public String getStatus() {
		return status;
	}


	public void setStatus(String status) {
		this.status = status;
	}
	
	

}
