package com.ashokit.miniproject3.utilemail;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;

import jakarta.mail.internet.MimeMessage;
@Component
public class EmailSend {
@Autowired
private JavaMailSender mailsender;//it just sends the email

public boolean sendmail(String to,String subject,String body) {
	boolean ismailsend = false;
	try {
	MimeMessage mimeMessage = mailsender.createMimeMessage();//it creates empty email message
	
	MimeMessageHelper helper=new MimeMessageHelper(mimeMessage);//we can set data by using MimeMessage but not recommonded as it has some issues so we MimeMessageHelper to set data
	
	helper.setTo(to);
	helper.setSubject(subject);
	helper.setText(body,true);//here true defines html text or links or images or files or music.
	
	mailsender.send(mimeMessage);
	return ismailsend = true;
	}
	catch(Exception e) {
		e.printStackTrace();
	}
	return ismailsend;
	
}
}
