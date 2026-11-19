package com.kodewala.control.flow;

public class TripPlanner {
	public String suggestPlan(String src, String dest, int budget) {
		String suggestion = null;

		if (budget <= 1000) {
			System.out.println("you can be in home only!!");
		} else if (budget > 1000 && budget <= 3000) {
			System.out.println("you can visit in city like lal bagh ");
		} else if (budget > 3000 && budget <= 5000) {
			System.out.println("You can hire a taxi and visit near by place like mysore  ");
		} else {
			System.out.println("you can visit goa !");
		}
		return suggestion;
	}
}
