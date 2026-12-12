package com.kodewala.pratice10;

import java.util.HashMap;
import java.util.Map;

public class PaymentGateway {
  
	public static void main(String[] args) {
		
		Map<Integer, String>transction = new HashMap<Integer, String>();
		    
		
		transction.put(1001,"SUCCESS");
		transction.put(1002,"PENDING:");
		transction.put(1003,"FAILD");
		
		System.out.println(transction);
		System.out.println("Remove transction:"+transction.remove(1003));
		
		System.out.println(transction);
		
		System.out.println("Transction 1003 Exist:"+transction.containsKey(1003));
	}
}

