package com.kodewala.exception.pratice3;

public class ATMService {
   
	public void validatepin(int pin) {
		
		if (pin<1000|| pin>9999) {
			throw new IllegalArgumentException("PIN must be excetly 4 digits");
		} 
		if (pin!=1234) {
			throw new IllegalArgumentException("Incorect ATM PIN");
		} 
		System.out.println("ATM Login Successful");
		System.out.println("Welcome to ATM Banking");
 }
}
