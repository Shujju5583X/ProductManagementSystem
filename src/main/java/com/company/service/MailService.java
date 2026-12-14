package com.company.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class MailService {
	@Autowired
	private JavaMailSender mail;

	public void mailsend(String email, String username, String role) {
		SimpleMailMessage message = new SimpleMailMessage();
		message.setTo(email);
		message.setSubject("You have registered as a " + role + ": " + username);
		message.setText("Dear, " + username + "\n\n" + "You have registered as " + role + " in our application" + "\n\n"
				+ "Regards, " + "\n Application Admin");
		mail.send(message);
		System.out.println("Email sent successfully");
	}

	public void updatemailsend(String email, String username, String role) {
		SimpleMailMessage message = new SimpleMailMessage();
		message.setTo(email);
		message.setSubject("Your role has been updated to" + role + ": " + username);
		message.setText("Dear, " + username + "\n\n" + "Your role has been update to this role " + role
				+ " in our Product Management System" + "\n\n" + "Regards," + "\n Application Admin");
		mail.send(message);
		System.out.println("Email sent successfully");
	}
}
