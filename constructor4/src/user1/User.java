package user1;

class SuperUser extends Object {
	SuperUser(int a) {
		super(); // calling super class no args constructor
		// execute remaining step if any
		// .......
	}
}

public class User extends SuperUser {

	String userName;
	String userId;
	String mobile;

	User(String _userName, String _userId, String _mobile) {
		super(23); // calling super class construct without arg.
					// first line of construct is either super or this .if you are not writing super
					// or this.
					// then compiler will consider super()
		
		this.userName = _userName;
		this.userId = _userId;
		this.mobile = _mobile;
	}
}
