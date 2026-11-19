package com.kodewala.pratice2;

public class SBI2 implements IBank2 {

	@Override
	public void openAccount(String customerName) {
		System.out.println("Customer name:" + customerName);

	}

	@Override
	public void loanInformation() {
		System.out.println("SBI provides loans at applicable interest rates");
	}
}
