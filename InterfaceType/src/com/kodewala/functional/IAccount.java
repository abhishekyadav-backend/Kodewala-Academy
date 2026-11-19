package com.kodewala.functional;

// @FunctionalInterface
public interface IAccount extends IAccountMgmt { // This is FunctionalInterface
	void openAccount(); // Only one abstract methode - SAM

	default void addBeni() {

	}
}