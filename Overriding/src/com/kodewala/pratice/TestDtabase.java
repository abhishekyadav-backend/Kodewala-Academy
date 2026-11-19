package com.kodewala.pratice;

public class TestDtabase {
  public static void main(String[] args) {
	
	  Database database1  = new MySQLDatabase();
	  Database database2  = new PostgreSQLDatabase();
	     
	  database1.connect();
	  database1.disconnect();
	  System.out.println("-----------------------------");
	  database2.connect();
	  database2.disconnect();
}
}
