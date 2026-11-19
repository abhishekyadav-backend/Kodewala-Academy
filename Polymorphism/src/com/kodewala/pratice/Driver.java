package com.kodewala.pratice;

class Develary extends Object {
	public void doDeliver() {
		System.out.println("Deliver.doDeliver().....Deliver");
	}
}

class ExpressBee extends Develary {
	public void doDeliver() {
    System.out.println("ExpressBee.doDeliver()....ExpressBee");
    
  }

}

class Ekart extends Develary {
	public void doDeliver() {
		System.out.println("Ekart.doDeliveer()....Ekart");
	}
}

public class Driver {
	public static void main(String[] args) {
		// Develary develary = new Develary();// int amount = 100;

		// compile time ---> it will check the methode in Delivery class
		// Runtime ---> it will call the method of in Delivery class
		// delivery.dodelivery(); compile time---->
		// Parent class can refer child class object
		Develary develary1 = (Develary) new ExpressBee();
		// compile ---> it will check the method of in delivery class
		// runtime ---> it will call the methode of ExpressBee class
		develary1.doDeliver();

		Develary del = new ExpressBee();

		ExpressBee expressBee = (ExpressBee) del;
		expressBee.doDeliver();
	}
}
