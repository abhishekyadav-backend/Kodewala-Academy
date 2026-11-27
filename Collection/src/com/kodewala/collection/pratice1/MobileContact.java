package com.kodewala.collection.pratice1;

import java.util.ArrayList;

public class MobileContact {

	public static void main(String[] args) {
		ArrayList<String> contact = new ArrayList<String>();

		contact.add("Abhi");
		contact.add("Neha");
		contact.add("Rohit");
		contact.add("Rahul");
		contact.add("Abhishek");
		contact.add("Aman");
		
		System.out.println("First contact:"+contact.get(0));
		System.out.println("Last contact:"+contact.get(contact.size()-1));
		
		System.out.println("Is Abhi avilable?"+contact.contains("Abhi"));
	}
}
