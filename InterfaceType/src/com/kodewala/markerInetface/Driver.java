package com.kodewala.markerInetface;

public class Driver {
   public static void main(String[]args) throws CloneNotSupportedException
   {
	   
	   Account account = new Account("Kodewala Academy","BTM Banglore", "78656985");
	   if (account instanceof Cloneable)
	   {
		   System.out.println("true .. allowed to preform the activity....");
	   }
	   else {
		   System.out.println("false");
	   }
   }
}
