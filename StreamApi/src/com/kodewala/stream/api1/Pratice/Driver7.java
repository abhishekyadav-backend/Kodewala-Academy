package com.kodewala.stream.api1.Pratice;

import java.util.ArrayList;
import java.util.List;

public class Driver7 {
  
	public static void main(String[] args) {
		
		List<Integer> numbers =  new ArrayList<Integer>();
		     numbers.add(50);
		     numbers.add(10);
		     numbers.add(40);
		     numbers.add(20);
		     numbers.add(30);
		     
		     numbers.stream().filter(n->n%2 == 0).map(n->n*2).sorted().forEach(System.out::println);
		
	}
}
