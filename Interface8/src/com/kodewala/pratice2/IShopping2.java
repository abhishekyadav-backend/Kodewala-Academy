package com.kodewala.pratice2;

public interface IShopping2 {
   void placeOder(int amount);
   default void deliveryPolicy() {
	   System.out.println("Standard delivery take 5 days");
   }
   static void shoppingRules() {
	   System.out.println("All order are subject to company policies");
   }
}
