package com.r360.tools.mockserver.service;

import com.r360.tools.mockserver.model.User;

public interface UserService {
	
	String login(User user);
         
    String save(User user);
    
    User findById(String userId);
         
    void deleteUserById(String id);
     
}
