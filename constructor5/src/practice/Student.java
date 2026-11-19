package practice;

class Person {
	Person() {
		System.out.println("person Constructor");
	}
}

public class Student extends Person {
  Student(){
	  System.out.println("Student Constructor");
  } 
  public static void main(String[]args) {
	  Student s = new Student();
  }
}