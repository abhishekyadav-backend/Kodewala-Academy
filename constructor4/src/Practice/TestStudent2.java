package Practice;

public class TestStudent2 {
 public static void main(String[]args) {
	 
	 Student2 s1 = new Student2();
	 Student2 s2 = new Student2("Abhi",16);
	 Student2 s3 = new Student2("Ravi",17,"A");
	 Student2 s4 = new Student2("mina",15,"B","Delhi");
	 
	 
	 System.out.println();
	 System.out.println("Name : "+s2.name+" "+"age: "+s2.age);
	 System.out.println("Name :"+s3.name+" "+"age: "+" "+"grade:"+s3.grade);
	 System.out.println("Name :"+s4.name+" "+"age:"+s4.age+" "+"grade :"+s4.grade+" "+"City:"+s4.city);
 }
}
