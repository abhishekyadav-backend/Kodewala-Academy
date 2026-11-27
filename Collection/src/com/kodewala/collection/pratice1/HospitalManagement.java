package com.kodewala.collection.pratice1;

import java.time.temporal.TemporalAmount;
import java.util.Scanner;
import java.util.concurrent.ForkJoinPool;

public class HospitalManagement {

	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);

		System.out.println("Enter number of patients:");
		int size = scanner.nextInt();

		double[] temperatures = new double[size];

		double totalTemperatures = 0;

		System.out.println("Enter patient temperatures:");

		for (int i = 0; i < temperatures.length; i++) {

			temperatures[i] = scanner.nextDouble();

			totalTemperatures = totalTemperatures + temperatures[i];
		}

		double average = totalTemperatures / temperatures.length;

		System.out.println("\n Patient temperatures Details:");

		for (int i = 0; i < temperatures.length; i++) {

			System.out.println("Patient" + (i + 1) + ":" + temperatures[i]);
		}
		System.out.println("\n Patents with High Temperatures:");

		for (int i = 0; i < temperatures.length; i++) {

			if (temperatures[i] > 100.4) {

				System.out.println("Patent" + (i + 1) + ":" + temperatures[i]);
			}
		}
	}
}
