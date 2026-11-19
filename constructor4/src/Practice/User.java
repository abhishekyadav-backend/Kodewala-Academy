package Practice;

public class User {

	String name;
	String email;
	String mobile;

	User() {
		this("Unknow");
	}

	User(String name) {
		this(name, "Not Available", "Not Available ");
	}

	User(String name, String email, String mobile) {
		this.name = name;
		this.email = email;
		this.mobile = mobile;
	}

}
