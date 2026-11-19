package com.kodewala.loop1;

import java.util.Scanner;

public class GuessNumber {
public static void main(String []args) {
	Scanner sc  = new Scanner(System.in);
	int luckyNumber = 13;
	int userEnter = 0;
	
	while (luckyNumber != userEnter)
	{
		System.out.println("please enter the number....");
		userEnter  = sc.nextInt();
		
		if(userEnter == luckyNumber)
		{
			System.out.println("you won!!!!!");
		}
		else
		{
			System.err.println("please try again");
		}
	}
}
}
