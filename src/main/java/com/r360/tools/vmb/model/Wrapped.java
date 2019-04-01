package com.r360.tools.vmb.model;

public class Wrapped {
	
	Message message;
	ThreadStatus thread;
	
	
	public Message getMessage() {
		return message;
	}
	public void setMessage(Message message) {
		this.message = message;
	}
	public ThreadStatus getThread() {
		return thread;
	}
	public void setThread(ThreadStatus thread) {
		this.thread = thread;
	}
	
	@Override
	public String toString() {
		return "Message : ["  + this.getMessage().toString() +  "], Thread : [" + this.getThread().toString() + "]";
	}
	

}
