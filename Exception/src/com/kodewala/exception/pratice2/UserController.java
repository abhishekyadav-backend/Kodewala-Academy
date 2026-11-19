package com.kodewala.exception.pratice2;

public class UserController {
   
	public static void main(String[] args) {
		 
		UserService service = new UserService();
		String name = "Abhishek";
		String email= "abhishek123@gmail.com";
		
		try { 
			service.registerUser(name, email);
		}
		catch (NullPointerException e) {
			System.out.println("Null Error:"+e.getMessage());
		}
		catch (IllegalArgumentException e) {
			System.out.println("Validate Error :"+e.getMessage());
		} 
		catch (Exception e) {
			System.out.println("Something went wrong");
		} 
		finally {
			System.out.println("Registration process complted");
		}
	}
}
