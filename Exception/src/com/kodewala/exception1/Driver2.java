package com.kodewala.exception1;

public class Driver2 {

	public static void main(String[] args) {

		System.out.println("Driver.main()START");
		Driver2 diver2 = new Driver2();

		diver2.dosomething();
		System.out.println("Driver.main()END");

	}

	public void dosomething() {

		System.out.println("Driver.dosomething()START");
		String name = null;
		int amount = 100;
		try {
			// Risky code---->code which may throw an exception
			
			amount = amount/0;
			
			System.out.println(name.length());
			System.out.println("After length()");
			
		} catch (NullPointerException e) {
			System.out.println("Name is null.......");
			e.printStackTrace();
		}
		catch (ArithmeticException e) {
			System.out.println("amount can not be / by Zero");
			e.printStackTrace();
			e.getMessage();
		}
		System.out.println("Driver2.doSomething()END");
	}
}