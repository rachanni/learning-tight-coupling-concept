package com.kutikuti.learningtightcouplingconcept.service;

public class EmailService {

	public void sendEmail(String to, String subject, String body) {
		
//		This would actually connect to the real email server
		System.out.println("SENDING REAL MAIL to: "+ to);
		System.out.println("Subject: "+ subject);
		System.out.println("Body: "+ body);
		System.out.println("-----------Email sent successfully--------------");
		
//		In real scenario, this might:
//		1. Connect to the SMTP server
//		2. Throw exceptions if server is down
//		3. Have network timeouts
//		4. Require authentication
	}
}
