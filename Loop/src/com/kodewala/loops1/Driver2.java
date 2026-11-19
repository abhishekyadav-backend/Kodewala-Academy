package com.kodewala.loops1;

public class Driver2 {
 public static void main(String[]args) {
	 
	 Customer user1 = new Customer("Abhi",10000,"987645853");
	 Customer user2 = new Customer("Abhishek",100,"998755853");
	 Customer user3 = new Customer("Avi",50,"3027645853");
	 
	 //create an array of fixed size
	 Customer user[] = new Customer[3];
	 
	 // input element at the index for fast access
	 user[0] = user1;
	 user[1] = user2;
	 user[2] = user3;
	 //input is fixed use for loop
	 for (int index = 0; index<user.length;index++) {
		 // decision to print only employee whose balance is below 2000						 
		 if (user[index].balance<200) {
			 System.out.println(user[index].name+" "+user[index].balance+" "+user[index].mobileNumber);
		 }
	 }
 } 
}
