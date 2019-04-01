package com.r360.tools.mockserver.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.r360.tools.mockserver.model.User;
import com.r360.tools.mockserver.repository.mysql.UserRepository;
 

 
 
@Service
public class UserServiceImpl implements UserService{
	
	@Autowired
	UserRepository userRepository;
	

    public String login(User user) {
    	
    	String msg = "";
    	User u = userRepository.findByPhone(user.getPhone());
    	
    	if(u!=null) {
    		if(u.getPassword().equals(user.getPassword())) {
    			msg = "User Authenticated Successfully.";
    		}
    		else {
    			msg = "Incorrect Password.";
    		}
    			
    	}
    	else {
    		msg = "User not found";
    	}
      
    	return msg;    	
    }

    
    public User findById(String userId) {
    	User u = userRepository.findByPhone(userId);
    	return u;    	
    }
     
    public String save(User user) {
    	
    	String msg = "";
    	
    	User uExists = findById(user.getPhone());
    	if(uExists!=null) {
    		msg = "Error: User already exists";
    		return msg;
    	}
    	
    	User u = userRepository.save(user);
        if(u == null) {
        	msg = "Error: unable to save user";
        }
        else {
        	msg = "User Saved Successfully";
        }
    	
        return msg;
    }
 
    public void deleteUserById(String phone) {

    	User u = userRepository.findByPhone(phone);
         userRepository.delete(u);
    	
    }
 
}
