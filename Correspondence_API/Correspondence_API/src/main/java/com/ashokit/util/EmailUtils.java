package com.ashokit.util;

import java.io.File;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;

import jakarta.mail.internet.MimeMessage;
@Component
public class EmailUtils {
	@Autowired
	private JavaMailSender mailSender;
	private Logger logger=LoggerFactory.getLogger(EmailUtils.class);

	public boolean sendMail(String subject, String to, String body, File file)  {
		boolean ismailsend = false;

		try {
		MimeMessage mimeMessage = mailSender.createMimeMessage();
	//	MimeMessageHelper helper = new MimeMessageHelper(mimeMessage);//it creates just a text which is non multiformat 
		MimeMessageHelper helper = new MimeMessageHelper(mimeMessage,true);//to attach files or anything you need to write true
		helper.setTo(to);
		helper.setSubject(subject);
		helper.setText(body,true);
		helper.addAttachment("HIG_ELIG-NOTICE", file);
		
		mailSender.send(mimeMessage);
		logger.info("MAIL SENT TO {}", to);
	}
	catch(Exception e) {
		logger.error("EXCEPTION OCCURED"+e);
	}
		return ismailsend=true;

	}

}
