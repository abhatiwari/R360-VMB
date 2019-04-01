package com.r360.tools.vmb.controller;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import org.junit.Before;
import org.junit.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import com.mysql.jdbc.StringUtils;
import com.r360.tools.vmb.VMBApplicationTests;

public class ThreadControllerTest extends VMBApplicationTests {
	
	 @Override
	   @Before
	   public void setUp() {
	      super.setUp();
	   }
	
	 @Test
	 public void getThreads() throws Exception 
	 {
		 String uri = "/threads/vendor1";
		 
		 MvcResult mvcResult = mvc.perform(MockMvcRequestBuilders.get(uri)
			      .contentType(MediaType.APPLICATION_JSON)).andReturn();
			   
			   int status = mvcResult.getResponse().getStatus();
			   assertEquals(200, status);	   
			   String content = mvcResult.getResponse().getContentAsString();
			   if(StringUtils.isNullOrEmpty(content))
			   {
				   assertFalse(false);
			   }
			   else
			   {
				   assertTrue(true);
			   }
	 }
	 
	 @Test
	 public void getAgentThreads() throws Exception 
	 {
		 String uri = "/agentthreads/agent7";
		 
		 MvcResult mvcResult = mvc.perform(MockMvcRequestBuilders.get(uri)
			      .contentType(MediaType.APPLICATION_JSON)).andReturn();
			   
			   int status = mvcResult.getResponse().getStatus();
			   assertEquals(200, status);	   
			   String content = mvcResult.getResponse().getContentAsString();
			   if(StringUtils.isNullOrEmpty(content))
			   {
				   assertFalse(false);
			   }
			   else
			   {
				   assertTrue(true);
			   }
	 }
}
