package com.kodewala.pratice2;

public class HDFC implements IBank2 {

	@Override
	public void loanInformation() {
		System.out.println("HDFC provide personal loans at applicable interest rates");

	}

	@Override
	public void openAccount(String customerName) {
		System.out.println("Customer Name:" + customerName);
	}

}
