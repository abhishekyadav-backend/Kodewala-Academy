package com.kodewala.exception.pratice1;

public class TestOrder {
  
	public static void main(String[] args) {
		OrderService  service = new OrderService();
		
		Customer c1  = new Customer(101,"Abhishek","abhishek@gmail.com");
		System.out.println("\n---- Scenario 1 -----");
		service.processOrder(c1, 10000, 2);
		
		Customer c2 = new Customer(102,"Rahul", null);
		
		System.out.println("\n----Scenario 2 ------");
		service.processOrder(null, 1000, 2);
		
		System.out.println("\n-----Scenario 3------");
		service.processOrder(c2,1000, 2);
		
		System.out.println("\n------Scenario 4-----");
		service.processOrder(c1, 10000, 0);
	}
}
