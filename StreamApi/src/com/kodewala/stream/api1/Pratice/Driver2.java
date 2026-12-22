package com.kodewala.stream.api1.Pratice;

import java.util.Arrays;
import java.util.List;

public class Driver2 {
	public static void main(String[] args) {
	
	List<Integer>number = Arrays.asList(10,15,20,25,30);
	
	number.stream().filter(x->x%2 ==1).forEach(System.out::println);
 }
}