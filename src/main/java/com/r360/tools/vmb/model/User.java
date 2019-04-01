package com.r360.tools.mockserver.model;

import java.io.Serializable;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;

import com.fasterxml.jackson.annotation.JsonIgnore;


@Entity
@Table(name = "users")
public class User implements Serializable{

	/**
	 * Generated Serial Version ID
	 */
	private static final long serialVersionUID = 5197528070106677824L;


	public User() {

	}

	public User(String phone, String pwd) {
		this.phone = phone;
		this.password = pwd;
	}

	@Id
	String phone;
	
	
	@NotNull
	@Column(name = "password")
	String password;

	@JsonIgnore
	@OneToMany(mappedBy="user")
	Set<Project> projects;
	

	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}

	/**
	 * Generating hashcode value on the basis of phone number only.
	 */
	@Override
	public int hashCode() {
		int divider = 3;
		long nm = Long.parseLong(phone);
		return (int) (nm/divider);
	}
 
	/**
	 * Checking equality on the basis of phone number. 
	 */
	@Override
	public boolean equals(Object obj) {
		if(this == obj)
			return true;
		if(obj == null)
			return false;
		if(!(obj instanceof User)) {
			return false;	
		}
		else {
			User user = (User)obj;
			
			if(this.getPhone().equals(user.getPhone())) {
				return true;
			}
			else {
				return false;
			}
		}
	}
	
	@Override
	public String toString() {
		return "Phone : " + this.getPhone();
	}
}
