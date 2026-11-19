package pratice;


public class Driver12 {
	public static void main(String[] args) {
		String str = "madam";
		StringBuilder sb = new StringBuilder(str);
		sb.reverse();
		if (str.equals(sb.toString())) {
			System.out.println("Palindrome");
		}else {
			System.out.println("Not palindrome");
		}
	}
}