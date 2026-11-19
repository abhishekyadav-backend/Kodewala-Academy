package com.kodewala.pratice1;

public class Transaction  implements ITransaction{
  public static void main(String[] args) {
	
	  Transaction transaction = new Transaction();
	  transaction.processTransaction();
	  System.out.println();
	  
	  ITransaction.auditTranssaction();
	  
}
}
