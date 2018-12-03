package com.r360.tools.mockserver.controller;

import static org.junit.Assert.assertEquals;

import org.junit.Before;
import org.junit.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import com.r360.tools.mockserver.MockServerApplicationTests;
import com.r360.tools.mockserver.model.Endpoint;

public class EndpointControllerTest extends MockServerApplicationTests {
	
	 @Override
	   @Before
	   public void setUp() {
	      super.setUp();
	   }
	 
	 @Test
	 public void endpointRegister() throws Exception {
		 
		 String uri = "/project/1/endpoint";
		 Endpoint obj=new Endpoint();
		   
		   obj.setEndPointName("createProject");
		   obj.setHeaders("Content-Type:application/json");
		   obj.setJsonBody("[{projectName:SAMS,studentId:1,courseId:23}]");
		   obj.setUrl("/createProject");
		   //obj.setTimestamp(2018-11-14 19:02:29);
		   //obj.setProject(project);
		   
		   String inputJson = super.mapToJson(obj);
		   
		   MvcResult mvcResult = mvc.perform(MockMvcRequestBuilders.post(uri)
				      .contentType(MediaType.APPLICATION_JSON_VALUE).content(inputJson)).andReturn();
				   
				   int status = mvcResult.getResponse().getStatus();
				   assertEquals(200, status);		   
	 }
	 
	 @Test
	 public void getEndpointList() throws Exception 
	 {
		 String uri = "/project/1/endpoint";
		 Endpoint obj1=new Endpoint();
		 
		 obj1.setId((long)1);
		 
		 String inputJson = super.mapToJson(obj1);
		 
		 MvcResult mvcResult = mvc.perform(MockMvcRequestBuilders.post(uri)
			      .contentType(MediaType.APPLICATION_JSON_VALUE).content(inputJson)).andReturn();
			   
			   int status = mvcResult.getResponse().getStatus();
			   assertEquals(200, status);	   
}
		   
}

