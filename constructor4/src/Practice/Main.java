package Practice;

public class Main {

	public static void main(String[] args) {

		User u1 = new User();
		User u2 = new User("Abhishek");
		User u3 = new User("Rahul", "rahul@gmail.com", "987654321");

		System.out.println(u1.name + " " + u1.email + " " + u1.mobile);
		System.out.println(u2.name + " " + u2.email + " " + u2.mobile);
		System.out.println(u3.name + " " + u3.email + " " + u3.mobile);

	}
}
