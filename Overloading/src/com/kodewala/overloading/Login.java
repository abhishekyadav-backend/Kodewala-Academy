package com.kodewala.overloading;

public class Login {
   public  void doLogin(String moblie, int otp) {
	   System.out.println("Login.doLogin(String moblile, int otp)");
   } 
   public String doLogin(String email,String password) {
	   System.out.println("Login.dologin(String email,String password)");
	   return "some value";
   } 
   public void doLogine(String gmail) {
	   System.out.println("Login.doLogine(String gmail)");
   }
}
