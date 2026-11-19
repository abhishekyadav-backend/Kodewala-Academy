package com.kodewala.interfaceclean;

import java.net.InterfaceAddress;

public class DataCleaner {

	public void clean(Object obj) { //

		if (obj instanceof Cleanable) {

			System.out.println("Allowed to perform the data cleanable");
		} else {
			System.out.println("Note Allowed");
		}
	}
}