package com.kodewala.exception.pratice1;

public class BankTransaction {
	public static void main(String[] args) {

	

	String accountHolder = null;
	int balance = 10000;
	int []transcationIds = {101,102,103};

	try
	{
		System.out.println("Transaction START");
		// Risky code
		System.out.println(accountHolder.length());
		// Risky code
		int result = balance / 0;
		// Risky code
		System.out.println(transcationIds[5]);
	}catch(NullPointerException e)
	{
		System.out.println("Account holder details are missing ");
	}catch(ArithmeticException e)
	{
		System.out.println("Invalid transaction calculation");
	} 
	catch(ArrayIndexOutOfBoundsException e)
	{
		System.out.println("Invalid transction ID");
	}
	System.out.println("Transaction END");
  }
}