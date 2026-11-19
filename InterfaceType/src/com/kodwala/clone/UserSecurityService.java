package com.kodwala.clone;

public class UserSecurityService {
	public void checkSecurity(Object user) {
		if (user instanceof ISecure) {
			System.out.println("Secure User");
		}
		else {
			System.out.println("Not a Secure User");
			
		}
	}  
	public static void main(String[] args) {
		UserSecurityService securityService  = new UserSecurityService();
		
		AdminUser adminUser = new AdminUser(101,"Abhishek");
		NormalUser  normalUser = new NormalUser(102,"Rahul");
		
		System.out.println("Admin User:");
		securityService.checkSecurity(adminUser);
        System.out.println("Normal User:");
        securityService.checkSecurity(normalUser);
	}
}