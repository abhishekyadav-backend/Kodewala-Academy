package com.kodewala.pratice;

public class NoArgument {
	void message() {
		System.out.println("No Argument is pass");
	}

	void message(String name) {
		System.out.println("Argument is pass: " + name);
	}

	public static void main(String[] args) {

		NoArgument noArgument = new NoArgument();
		noArgument.message();
		noArgument.message("Abhi");
	}
}
