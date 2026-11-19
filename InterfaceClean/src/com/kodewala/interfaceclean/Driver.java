package com.kodewala.interfaceclean;

public class Driver {
	public static void main(String[] args) {

		User user = new User("KWD123","Kodewala Academy");
		DataCleaner cleaner = new DataCleaner();
		// celaning the user object........
		cleaner.clean(user);
	}
}
