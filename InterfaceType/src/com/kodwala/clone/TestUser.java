package com.kodwala.clone;

public class TestUser {
   
	public static void main(String[] args) throws CloneNotSupportedException {
		
		// original object
		User user1 = new User(123,"Abhi","abhi@234gmail.com");
		
		
		// Cloning object
		
		User user2 = (User)user1.clone();
		System.out.println("Original User Detail");
		System.out.println(user1.userId);
		System.out.println(user1.userName);
		System.out.println(user1.email);
		
		System.out.println();
		
		System.out.println("\nCloned User Details:");
		System.out.println(user2.userId);
		System.out.println(user2.userName);
		System.out.println(user2.email);
		
		System.out.println("\n Are both object same?"+(user1==user2));
	}
}
