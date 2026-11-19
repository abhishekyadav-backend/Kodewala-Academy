package Practice;

public class Student {
  String name;
  String id;
  int age;
  
  Student(){
	 this("Abhishek","uk12365",25); 
  }
  Student(String name,String id,int age) {
	  this.name = name;
	  this.id = id;
	  this.age = age;
  }
}
