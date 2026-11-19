package com.kodewala.pratice4;

public class SMSNotification implements INotification{

	@Override
	public void sendNotification(String message) {
		System.out.println("SMS notification"+message);
		
	}

	@Override
	public void getNotificationStatus() {
		
		System.out.println("SMS notification satus:Sent");
	}

	
}
