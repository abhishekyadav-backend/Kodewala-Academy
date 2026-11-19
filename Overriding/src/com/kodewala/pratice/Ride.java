package com.kodewala.pratice;

 class Ride {
  void calculateFare() {
	  System.out.println("calculate ride Fare");
  }
}
 class  BikeRide extends Ride{
	 @Override
	 void calculateFare() {
		 System.out.println("Bike ride fare :Rs.50");
	 }
 } 
 class CareRide extends Ride{
	 @Override
	 void calculateFare() {
		 System.out.println("Care ride fare :Rs 150");
	 }
 }