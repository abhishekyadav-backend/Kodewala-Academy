package com.kodewala.inte.pratice;

public interface Notification {
   default void  sendNotification() {
	  System.out.println("Notification sent");
  }
}
