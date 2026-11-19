package com.kodewala.pratice;

public class TestBank {
 public static void main(String[] args) {
	 
	 Bank b1 = new SavingsBank();
	  b1.calculateInterest();
	  
	  System.out.println("------------------");
	  
	  Bank b2 = new FixedDeposite();
	  b2.calculateInterest();
}
}
