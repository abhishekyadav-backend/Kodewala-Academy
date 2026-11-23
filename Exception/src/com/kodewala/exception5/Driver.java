package com.kodewala.exception5;

public class Driver {
  
	public static void main(String[] args) {
		
		System.out.println("Driver.mai()START");
		PaymentMgmt mgmt = new PaymentMgmt();
		//mgmt.dopayment("875586346",1200 );
		
		try {
			mgmt.dopayment("646546678", 1200);
		} catch (Exception e) {
			e.printStackTrace();
		}
		System.out.println("Driver.main()START");
	}
}
