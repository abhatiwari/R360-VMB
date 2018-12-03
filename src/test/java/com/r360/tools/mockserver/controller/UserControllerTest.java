package com.r360.tools.mockserver.controller;

import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import com.r360.tools.mockserver.MockServerApplicationTests;
import com.r360.tools.mockserver.model.User;

public class UserControllerTest extends MockServerApplicationTests {
	
	 @Override
	   @Before
	   public void setUp() {
	      super.setUp();
	   }
	
	@Test
	public void register() throws Exception {
	   String uri = "/register-user";
	   User product = new User();
	   product.setPhone("9873764895");
	   product.setPassword("543210");
	   
	   String inputJson = super.mapToJson(product);
	   
	   MvcResult mvcResult = mvc.perform(MockMvcRequestBuilders.post(uri)
	      .contentType(MediaType.APPLICATION_JSON_VALUE).content(inputJson)).andReturn();
	   
	   int status = mvcResult.getResponse().getStatus();
	   assertEquals(200, status);
	}
	
	@Test
	public void login() throws Exception {
	   String uri = "/login";
	   
	   User user = new User();
	   user.setPhone("9873764895");
	   user.setPassword("543210");
	   
	   String inputJson = super.mapToJson(user);
	   
	   MvcResult mvcResult = mvc.perform(MockMvcRequestBuilders.post(uri)
	      .accept(MediaType.APPLICATION_JSON_VALUE).content(inputJson)).andReturn();
	

	   
	   int status = mvcResult.getResponse().getStatus();
	   assertEquals(200, status);
	}

}
