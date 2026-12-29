package com.kodewala.stream.api.pratice3;

import java.util.Arrays;
import java.util.List;

public class BankingApplication2 {

	public static void main(String[] args) {

		List<Integer> transctions = Arrays.asList(5000, 60000, 10000, 300, 20000, 567890, 3000, 200, 5);
		
		 transctions.stream().filter(t->t >10000).forEach(c->System.out.println(c));
		
		 transctions.stream().filter(t->t >10000).map(t->t* 5/100).forEach(k->System.err.println(k));
	}
}
