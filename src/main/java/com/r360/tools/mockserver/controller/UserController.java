package com.r360.tools.mockserver.controller;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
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
	
	@Value("${app.host.port}")
	 private String hostPort;
	
	@Value("${app.host.ip}")
	 private String hostIp;
	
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
	public String login(@RequestBody User user, HttpServletResponse response) {
		
		String result = userService.login(user);	
		
		int status = 0;
		if(result.contains("Error")) {
			status = -1;
		}
		else {
			status = 1;
		}
		
		// create cookie and set it in response
		Cookie ipCookie = new Cookie("hostIp", hostIp );
		Cookie portCookie = new Cookie("hostPort", hostPort );

		response.addCookie(ipCookie);
		response.addCookie(portCookie);
		
		return "{\"message\":\""+ result +"\", \"status\":\"" + status + "\" }";
	}
	
	
}
