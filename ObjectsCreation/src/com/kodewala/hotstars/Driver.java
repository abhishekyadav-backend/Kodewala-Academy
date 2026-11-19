package com.kodewala.hotstars;

import java.util.Iterator;

import com.kodewala.hotstar.user.User;

public class Driver {
	public static void main(String[] args) {
		
	    for (int i =0; i<10900;i++) { //1000 user are using the application
		User u1 = new  User("guest","free");
		
	}
		System.out.println("Total live user are: "+User.liveUserCount );
	}
}


