package com.kodewala.pratice;

public class User {
  String username;
  int userId;
  
  static {
	  System.out.println("user class loaded");
  }
  public User(String username,int userId) {
	  System.out.println("User constructor called");
	  this.username=username;
	  this.userId = userId;
  }
}
