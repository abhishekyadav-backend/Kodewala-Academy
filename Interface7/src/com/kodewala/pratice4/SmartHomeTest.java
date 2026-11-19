package com.kodewala.pratice4;

public class SmartHomeTest {
   public static void main(String[] args) {
	
	   SmartDevice device = new SmartDevice();
	   device.turnOn();
	   device.turnOff();
	   
	   System.out.println();
	   
	   device.startFan();
	   device.stopFan();
}
}
