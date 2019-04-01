package com.r360.tools.vmb.utility;

import javax.mail.internet.MimeMessage;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
public class EmailController {
	
	@Autowired
	private JavaMailSender sender;
	
	@Value("${send.email.to}")
	private String emailTo;
	
	public void sendEmail(String subject, String orderNo, String msgBody, String threadStatus) throws Exception {
		try {
			MimeMessage message = sender.createMimeMessage();		
			MimeMessageHelper helper = new MimeMessageHelper(message);
	
			helper.setTo(emailTo); //
			helper.setText("<html><body>Hello Sir/Ma'am, A ticket has been generated for your Order No. <h3>"+orderNo+"</h3> and Status:"+threadStatus+"<body></html>", true);
			helper.setSubject(subject);

		sender.send(message);
		}
		catch (Exception ex) {
			System.out.println(ex.getMessage());
		}
	}	
	
	/* This method can be called instead of the above method when needed */
	public void sendEmailTo(String subject, String orderNo, String msgBody, String threadStatus, String emailTo) throws Exception {
		try {
			MimeMessage message = sender.createMimeMessage();		
			MimeMessageHelper helper = new MimeMessageHelper(message);
	
			helper.setTo(emailTo);//
			helper.setText("<html><body>Hello Sir/Ma'am, A ticket has been generated for your Order No. <h3>"+orderNo+"</h3> and Status:"+threadStatus+"<body></html>", true);
			helper.setSubject(subject);

		sender.send(message);
		}
		catch (Exception ex) {
			System.out.println(ex.getMessage());
		}
	}	
}
