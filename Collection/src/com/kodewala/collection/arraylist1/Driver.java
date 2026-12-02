package com.kodewala.collection.arraylist1;

public class Driver {
   
	public static void main(String[] args) {
		// 1 store the price ---> container which holds integer value
		int price [] = {200,5000,100,200,300,500,23456,5600};
		
		// 2 process ----> find the price value above 10000
		for(int index = 0;index<price.length;index++) {
			
			int currentPrice = price[index];
			
			// System.out.println("Currentprice is:"+Currentprice); 
			
			if (currentPrice >1000 ) {
				
				System.out.println(currentPrice);
			}
		}
	}
}
