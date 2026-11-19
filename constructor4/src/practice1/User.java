package practice1;

public class User {
	String name;
	int age;
	String city;

	User() {
		this("Abhishek");
	//	System.out.println("User()");
	}

	User(String name) {
		this(name, 22);
	//	System.out.println("User(String)");
	}

	User(String name, int age) {
		this(name, age, "Bangalore");
		//System.out.println("User(String,int)");
	}

	User(String name, int age, String city) {
		this.name = name;
		this.age = age;
		this.city = city;
	}
}
