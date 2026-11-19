package com.kodewala.control.flow;

public class Driver2 {
	public static void main(String[] args) {

		TripPlanner planner = new TripPlanner();
		String response = planner.suggestPlan("BLR", "GOA", 85000);

		System.out.println("response");

	}
}
 