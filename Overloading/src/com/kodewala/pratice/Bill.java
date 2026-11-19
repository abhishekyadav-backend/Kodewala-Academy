package com.kodewala.pratice;

public class Bill {
 void calculateBill(int quantity, int price) {
	 int total =quantity*price;
	 System.out.println("Total bill:"+total);
	 
 }
 void calculateBill(double amount) {
	 System.out.println("Bill amount:"+amount);
 } 
 public static void main(String[] args) {
	Bill bill = new Bill();
	
	
	bill.calculateBill(5, 200);
	bill.calculateBill(360.56);
}
}
