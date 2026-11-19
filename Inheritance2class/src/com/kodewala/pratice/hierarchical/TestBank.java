package com.kodewala.pratice.hierarchical;

public class TestBank {
	public static void main(String[] args) {

		SavingsAccount savingsAccount = new SavingsAccount("6514654654", 51454, 4.5);
		CurrentAccount currentAccount = new CurrentAccount("1654454", 50000, 10000);
		
		System.out.println("---Saving Account---");
		savingsAccount.displaySavingsAccount();

		System.out.println("----CurrentAccount-----");
        currentAccount.displayCurrentAccount();
	}
}
