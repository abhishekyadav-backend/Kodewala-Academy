package pratice;

public class IntenExample3 {
	public static void main(String[] args) {
		String s1 = new String("Code");
		String s2 = new String("Code");

		String s3 = s1.intern();
		String s4 = s2.intern();

		System.out.println(s1 == s3);
		System.out.println(s3 == s4);
		System.out.println(s1 == s3);
		System.out.println(s2.equals(s3));
	}
}
