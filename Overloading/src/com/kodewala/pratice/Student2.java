package com.kodewala.pratice;

public class Student2 {
  void showDetails(String name) {
	  System.out.println("Student name:"+name);
  } 
  void showDetails(String name,int age) {
	  System.out.println("Strudent Name:"+name+" "+"and Age: "+age);
  } 
  public static void main(String[] args) {
	  Student2 student2 = new Student2();
	 
	  student2.showDetails("Abhi");
	  student2.showDetails("Abhi", 20);
}
}
