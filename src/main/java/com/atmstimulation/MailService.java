package com.atmstimulation;
import jakarta.mail.*;
import jakarta.mail.internet.*;
import java.util.Properties;

import javax.swing.JOptionPane;

public class MailService {

	public static void sendMail(String receiver, String subject,String body) {
		final String sender="shivanipal127@gmail.com";
		final String password="ksal hjtt xoay lkww";
		
		Properties props=new Properties();
		props.put("mail.smtp.host", "smtp.gmail.com");
		props.put("mail.smtp.port","587");
		props.put("mail.smtp.auth","true");
		
		props.put("mail.smtp.starttls.enable","true");
		
		Session session=Session.getInstance(props,new Authenticator() {
			protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication(sender, password);
            }
			
		});
		
		 try {
	            Message msg = new MimeMessage(session);
	            msg.setFrom(new InternetAddress(sender));
	            msg.setRecipients(Message.RecipientType.TO, InternetAddress.parse(receiver));
	            msg.setSubject(subject);
	            msg.setText(body);

	            Transport.send(msg);
	            System.out.println("Email Sent Successfully!");
	        } catch (Exception e) {
	        	e.printStackTrace();
	        	JOptionPane.showMessageDialog(null,"Something went wrong");
	        }
	}
    
	
}
