package pratice;

public class IntenExample5 {
	public static void main(String[] args) {
		String s1 = "ja" + "va";
		String s2 = "java";

		String s3 = "ja";
		String s4 = s3 + "va";
		String s5 = s4.intern();

		System.out.println(s1 == s2);
		System.out.println(s2 == s4);
		System.out.println(s1 == s4);
		System.out.println(s2 == s5);
		System.out.println(s4 == s5);
		System.out.println(s4.equals(s5));
	}
}
