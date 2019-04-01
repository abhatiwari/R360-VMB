package com.r360.tools.vmb.controller;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Before;
import org.junit.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import com.r360.tools.vmb.VMBApplicationTests;
import com.r360.tools.vmb.model.Message;

public class ResponseControllerTest extends VMBApplicationTests {
	
	 @Override
	   @Before
	   public void setUp() {
	      super.setUp();
	   }
	
	@Test
	public void saveMessage() throws Exception {
	   String uri = "/responseMessage/93a3343e-cd51-4599-bb1c-738be8cec43f/RESOLVED";
	   Message message = new Message();
	   message.setOrderNo("9003");
	   message.setVendorId("vendor1");
	   message.setSubject("Laptop");
	   message.setMessageBody("Dell Inspiron 1234 is working fine.");
	   message.setThreadId("93a3343e-cd51-4599-bb1c-738be8cec43f");
	   
	   String inputJson = super.mapToJson(message);
	   
	   MvcResult mvcResult = mvc.perform(MockMvcRequestBuilders.post(uri)
			      .contentType(MediaType.APPLICATION_JSON).content(inputJson)).andReturn();
			   
			   int status = mvcResult.getResponse().getStatus();
			   assertEquals(200, status);		   
			   
			   String content = mvcResult.getResponse().getContentAsString();
			   Message msg = super.mapFromJson(content, Message.class);
			   assertTrue(msg.getMessageId() != 0);
	}
}
