package com.r360.tools.mockserver.controller;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.List;

import org.junit.Before;
import org.junit.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import com.r360.tools.mockserver.MockServerApplicationTests;
import com.r360.tools.mockserver.model.Project;
import com.r360.tools.mockserver.model.User;

public class ProjectControllerTest extends MockServerApplicationTests {
	
	 @Override
	   @Before
	   public void setUp() {
	      super.setUp();
	   }
	
	
	@Test
	public void getProjectList() throws Exception {
	   String uri = "users/1234567890/projects";
	   
	   MvcResult mvcResult = mvc.perform(MockMvcRequestBuilders.get(uri)
	      .accept(MediaType.APPLICATION_JSON_VALUE)).andReturn();
	

	   
	   int status = mvcResult.getResponse().getStatus();
	   assertEquals(200, status);
	   
	   String content = mvcResult.getResponse().getContentAsString();
	   Project[] productlist = super.mapFromJson(content, Project[].class);
	   assertTrue(productlist.length > 0);
	}
	
/*	@Test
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
	}*/

}
