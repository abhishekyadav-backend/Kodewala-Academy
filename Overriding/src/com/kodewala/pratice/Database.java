package com.kodewala.pratice;

public class Database {
	void connect() {
		System.out.println("Connect to database");
	}

	void disconnect() {
		System.out.println("Disconnect from database");
	}
}

class MySQLDatabase extends Database {
	@Override
       void connect() {
    	   System.out.println("Connect the MySQL database");
       } 
	@Override
       void disconnect() {
    	   System.out.println("Disconnect the MySQL database");
       }
}
class PostgreSQLDatabase extends Database{
	@Override
	void connect() {
		System.out.println("Connected to PostgreSQL database");
	}
	@Override
	void disconnect() {
		System.out.println("Disconnect to postgreSQL database");
	}
}