package com.r360.tools.mockserver.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.r360.tools.mockserver.model.User;
import com.r360.tools.mockserver.service.UserService;

@Controller
public class UserController {
	
	@Autowired
	UserService userService;

	@RequestMapping(value="/register-user", method = RequestMethod.POST)
	@ResponseBody
	public String register(@RequestBody User user) {
		
		String result = userService.save(user);	
		int status = 0;
		if(result.contains("Error")) {
			status = -1;
		}
		else {
			status = 1;
		}
		 
		String resultant =  "{\"message\":\""+ result +"\", \"status\":\"" + status +"\" }";
		 
		return resultant;
	}

	@RequestMapping(value="/login", method = RequestMethod.POST)
	@ResponseBody
	public String login(@RequestBody User user) {
		
		String result = userService.login(user);	
		
		int status = 0;
		if(result.contains("Error")) {
			status = -1;
		}
		else {
			status = 1;
		}
		return "{\"message\":\""+ result +"\", \"status\":\"" + status + "\" }";
	}
}
