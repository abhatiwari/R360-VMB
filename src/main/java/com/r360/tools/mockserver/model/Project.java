/**
 * 
 */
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
@Table(name = "project")
public class Project implements Serializable {

	/**
	 *  Generated Serial  Version ID
	 */
	private static final long serialVersionUID = -4616684294517893170L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Long id;

	
	@JsonIgnore
	@ManyToOne
	@JoinColumn(name = "user_id", referencedColumnName = "phone")
	User user;

	@Column(name = "name")
	String name;

	@Size(min = 0, max = 1000)
	@Column(name = "description")
	String description;

	@Column(name = "timestamp")
	@CreationTimestamp
	Timestamp timestamp;
	
	@Column(name = "deployed")
	Boolean deployed;

	
	/* Setters and Getters */
	
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Timestamp getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(Timestamp timestamp) {
		this.timestamp = timestamp;
	}

	public Boolean getDeployed() {
		return deployed;
	}

	public void setDeployed(Boolean deployed) {
		this.deployed = deployed;
	}

	/*
	 * As per business requirements User Phone, Project Name and Timestamp are sufficient to uniquely
	 * identify an entry. (non-Javadoc)
	 * 
	 * @see java.lang.Object#equals(java.lang.Object)
	 */
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Project other = (Project) obj;
		if (this.getUser().getPhone().equals(other.getUser().getPhone())) {
			return other.getName().equals(this.getName());
		} else {
			return false;
		}
	}
	

	/*
	 * As per business requirements User Phone, Project Name are sufficient to uniquely
	 * identify an entry. (non-Javadoc)
	 * 
	 * @see java.lang.Object#hashCode()
	 */  
	@Override
	public int hashCode() {
		//int  result = (int) ((this.getTimestamp()!=null?this.getTimestamp().getTime():0) / this.getUser().getPhone().length());
		int result = this.getUser().getPhone().length();
		result += this.getName().length();
	
		for(char i : this.getUser().getPhone().toCharArray()) {
			result += i;
		}
		
		return result/3;
	}
	
	
	@Override
	public String toString() {
		
		return "Project : " + this.getName() + ", User Phone : " + this.getUser().getPhone();
	}

}
