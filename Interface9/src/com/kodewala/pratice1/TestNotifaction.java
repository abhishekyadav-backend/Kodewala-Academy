package com.kodewala.pratice1;

public class TestNotifaction {
  
	public static void main(String[] args) {
		EmailNotifaction e1 = new EmailNotifaction();
		e1.sendEmail();
		System.out.println();
		e1.sendSMS();
	}
}
