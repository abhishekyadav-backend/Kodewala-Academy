package com.kodewala.pratice2;

public class TestBank2 {

	public static void main(String[] args) {

		SBI2 b2 = new SBI2();
		b2.openAccount("Abhi");
		b2.loanInformation();

		HDFC d2 = new HDFC();
		d2.openAccount("Rahul");
		d2.loanInformation();
	}
}
