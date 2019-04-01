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

public class MessageControllerTest extends VMBApplicationTests {
	
	 @Override
	   @Before
	   public void setUp() {
	      super.setUp();
	   }
	
	@Test
	public void saveMessage() throws Exception {
	   String uri = "/message/agent7";
	   Message message = new Message();
	   message.setOrderNo("9003");
	   message.setSendingUserId("agent7");
	   message.setSubject("Laptop");
	   message.setVendorId("vendor1");
	   message.setMessageBody("Dell Inspiron 1234");
	   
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
