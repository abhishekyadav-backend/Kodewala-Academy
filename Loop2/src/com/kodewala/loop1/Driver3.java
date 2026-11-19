package com.kodewala.loop1;

public class Driver3 {
	


		public static void main(String[] args) {
	       
			String cities[] = new String[7];
			
			cities[0] = "Banglore";
			cities[1] = "Chenni";
			cities[2] = "Mubai";
			cities[3] = "Delhi";
			cities[4] = "Surate";
			cities[5] = "Simla";
			cities[6] = "Srinagar";
			
			for (int index=0;index<cities.length;index++) 
			{
				if (cities[index].contains("S"))
				{
					System.out.println("city starting with 'S' : "+cities[index]);
				}
			}
		}
	}


