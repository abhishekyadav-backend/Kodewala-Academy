package com.kodewala.pratice2;

public interface IBank2 {
	void openAccount(String customerName);

	default void loanInformation() {
		System.out.println("Bank provide loan facilities");
	}
}
