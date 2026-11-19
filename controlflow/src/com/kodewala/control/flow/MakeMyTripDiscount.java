package com.kodewala.control.flow;

public class MakeMyTripDiscount {

	public int calculateDiscount(int fare) {
		int discount = 0;
		// fare of 5000 and below gets no discount
		if (fare < 5000) {
			discount = 0;
			System.out.println("Discount is " + discount);
		}
		// fare between 5000 to 10000 gets 10% discount
		else if (fare > 5000 && fare < 10000) {
          discount = (fare*10)/100;
          System.out.println("Discount is 10% of fare which is "+discount);
		} 
		// fare above 10000 gets 15% dicount
		else if (fare==10000) {
			discount =(fare*15)/100;
			System.out.println("Discount is 15% of fare which is "+discount);
		}
		else if(fare>10000) {
			discount = 1250;
			System.out.println("Discount :"+discount);
		}
		return discount;
	}

}
