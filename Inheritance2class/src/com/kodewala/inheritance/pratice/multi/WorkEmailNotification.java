package com.kodewala.inheritance.pratice.multi;

public class WorkEmailNotification extends EmailNotification {
	@Override

	 public void sendNotification() {
		 System.out.println("Sending a work email notification");
	 }
}
