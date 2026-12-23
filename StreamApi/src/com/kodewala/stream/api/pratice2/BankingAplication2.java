package com.kodewala.stream.api.pratice2;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class BankingAplication2 {

	public static void main(String[] args) {

		List<Integer> transcctionId = Arrays.asList(105, 102, 101, 105, 103, 102, 104, 101);
         
		List<Integer> uniqueIds = transcctionId.stream().distinct().sorted().collect(Collectors.toList());
		
		System.out.println(uniqueIds);
	}
}
