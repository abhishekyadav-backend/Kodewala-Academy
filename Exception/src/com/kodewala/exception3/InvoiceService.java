package com.kodewala.exception3;

public class InvoiceService {
 
	public void generateInvoice() {
		//Get customer and order details from database
		// [Connection with database -----> create db]+
		//[get details from db]
		
		
		try {
			
			connectionDtatabase(); // creating connection
			String name = "dgjhjgdhjk";
			name.lastIndexOf("a");
			System.out.println("Generating an Invoice......");
			
			System.exit(0); // Killing JVM
			
			// colsing
			closeDbConnection();
			
		}catch (Exception e) {
			System.out.println("some exception");
			e.printStackTrace();
		}
		finally {// manadatory executable block (Exception OR No Exception)
			System.out.println("I am inside finally block......");
		}
	}

	private void closeDbConnection() {
		
		
	}

	private void connectionDtatabase() {
		
		
	}
}
