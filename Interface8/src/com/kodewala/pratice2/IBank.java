package com.kodewala.pratice2;

public interface IBank {
 void withdraw(int amount);
 default void chekBalance() {
	 System.out.println("Your account balance is avilable");
 }
}
