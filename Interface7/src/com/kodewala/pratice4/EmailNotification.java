package com.kodewala.pratice4;

public class EmailNotification implements INotification {

	@Override
	public void sendNotification(String message) {
		System.out.println("Email notification sent:"+message);
		
	}

	@Override
	public void getNotificationStatus() {
	System.out.println("Email notification status:Sent");	
		
	}

}
