package com.r360.tools.mockserver.model;

import java.io.Serializable;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


@Document(collection = "responses")
public class Response implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 3241240626741352191L;

	@Id
    String id;
	
	// 19th- Nov
	// TODO: make message variable compatible with nested json data  - use some json library to read and store data in mongodb
	
    String name;
    String message;
    Boolean active;
    String endpointId;
    String userId;
	String projectId;
    
    public Response() {
    	
    }
    
    public Response(String name, String message, Boolean active, String endpointId, String userId, String projectId) {
    	
    	this.name = name;
    	this.message = message;
    	this.active = active;
    	this.endpointId = endpointId;
    	this.userId = userId;
    	this.projectId = projectId;
    	
    }
    
    public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public Boolean getActive() {
		return active;
	}
	public void setActive(Boolean active) {
		this.active = active;
	}
	public String getEndpointId() {
		return endpointId;
	}
	public void setEndpointId(String endpointId) {
		this.endpointId = endpointId;
	}
    
    public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getProjectId() {
		return projectId;
	}

	public void setProjectId(String projectId) {
		this.projectId = projectId;
	}

	@Override
    public String toString() {
    	return "[Response : Endpoint ID : " + this.getEndpointId() + ", Response Name : " + this.getName()
    	+ ", Active : " + this.getActive() + ", Project ID :" + this.getProjectId()
    	+ ", User ID : " + this.getUserId() + "]";
    }

}
