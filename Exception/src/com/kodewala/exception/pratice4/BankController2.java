package com.kodewala.exception.pratice4;

public class BankController2 {
	public static void main(String[] args) {

	

	BankService3 service = new BankService3();

	int balance = 10000;

	int withdrawalAmount = 15000;

	try
	{
		service.withdraw(balance, withdrawalAmount);

	}catch(InsufficientBalanceException e)
	{

		System.out.println("Withdrawal Failed:" + e.getMessage());
	}
    }
}