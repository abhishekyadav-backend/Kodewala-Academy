package com.kodewala.collection.arraylist1;

import java.util.ArrayList;

public class Driver {
   
	public static void main(String[] args) {
		
		
		ArrayList<String>cities = new ArrayList<String>();
		
		
		cities.add("Bangalore");
		cities.add("Mysore");
		cities.add("Hyd");
		cities.add("CH");
		cities.add("AHM");
		cities.add("DL");
		cities.add("Mumbai");
		
		
		cities.remove(0);
		cities.remove(3);
		cities.add(2,"SLR");
		System.out.println(cities);
		
	}
}
