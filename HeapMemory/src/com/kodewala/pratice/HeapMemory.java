package com.kodewala.pratice;

import java.util.ArrayList;
import java.util.List;

public class HeapMemory {
   
	public static void main(String[] args) {
		
		
		List<byte[]>list = new ArrayList<>(); 
		
		while (true) {
			byte[]data = new byte [1024*1024];
			
			list.add(data);
			System.out.println("1 MB memory allocated");
		}
	}
}
