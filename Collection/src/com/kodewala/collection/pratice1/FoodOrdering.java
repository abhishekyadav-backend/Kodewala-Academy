package com.kodewala.collection.pratice1;

import java.util.ArrayList;

public class FoodOrdering {
  
	public static void main(String[] args) {
		
		ArrayList<String> foodItem = new ArrayList<String>();
		
		foodItem.add("Pizza");
		foodItem.add("Dosa");
		foodItem.add("Burger");
		foodItem.add("Dosa");
		foodItem.add("Pizza");
		foodItem.add("Idli");
		foodItem.add("Biryani"); 
		
		for(int i = 0;i<foodItem.size();i++) {
			
			System.out.println("Index:" + i + ",Food:" + foodItem.get(i));
		}
	}
}
