package com.r360.tools.mockserver.model;

import java.io.Serializable;
import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.CreationTimestamp;

import com.fasterxml.jackson.annotation.JsonIgnore;

/**
 * @author Abha
 *
 */
@Entity
@Table(name = "endpoint")
public class Endpoint implements Serializable{

	/**
	 *  Generated Serial  Version ID
	 */
	private static final long serialVersionUID = -4616684294517893170L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Long id;
	
	@JsonIgnore
	@ManyToOne
	@JoinColumn(name = "project_id", referencedColumnName = "id")
	Project project;
	
	@Column(name = "endPoint_name")
	String endPointName;
	
	@Column(name = "url")
	String url;

	@Column(name = "headers")
	String headers;


	@Size(min = 0, max = 1000)
	@Column(name = "json_body")
	String jsonBody;

	@Column(name = "timestamp")
	@CreationTimestamp
	Timestamp timestamp;
	
	

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Project getProject() {
		return project;
	}

	public void setProject(Project project) {
		this.project = project;
	}

	public String getEndPointName() {
		return endPointName;
	}

	public void setEndPointName(String endPointName) {
		this.endPointName = endPointName;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public String getHeaders() {
		return headers;
	}

	public void setHeaders(String headers) {
		this.headers = headers;
	}

	public String getJsonBody() {
		return jsonBody;
	}

	public void setJsonBody(String jsonBody) {
		this.jsonBody = jsonBody;
	}

	public Timestamp getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}
	
	
	
	

	

}
