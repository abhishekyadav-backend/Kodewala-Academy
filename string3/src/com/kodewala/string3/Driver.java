package com.kodewala.string3;

public class Driver {
public static void main(String[] args) {
	
	String s1 = "This"+"is from"+"kodewala Academy Banglore";
	System.out.println(s1);
	
	String s2 ="kodewala";// scp 
	String s3 = "Acadmey";// scp 
	
	
	String s4 = s2+ s3;//heap ----> new StringBuulder();
	System.out.println(s4);
	
	String s5 = "kodewalaAcadmey";//scp
	
	System.out.println(s5==s4);// false
	System.out.println(s5==s4.intern());
}
}
