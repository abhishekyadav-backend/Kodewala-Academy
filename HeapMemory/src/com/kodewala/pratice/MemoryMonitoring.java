package com.kodewala.pratice;

import javax.management.RuntimeErrorException;

public class MemoryMonitoring {
	public static void main(String[] args) {

		Runtime runtime = Runtime.getRuntime();

		// total allocated heap memory
		long totalMemory = runtime.totalMemory();

		// free memory inside allocated heap
		long freeMemory = runtime.freeMemory();

		// Maximum heap memory

		long maxMemory = runtime.maxMemory();

		// Convert byte into MB
		System.out.println("Total memory:" + totalMemory / (1024 * 1024) + "Mb");
		System.out.println("Free Memory:" + totalMemory / (1024 * 1024) + "MB");

		System.out.println("Maximum Memory:" + maxMemory / (1024 * 1024) + "MB");
	}
}
