package pratice;

public class IntenExample7 {
	public static void main(String[] args) {
		String s1 = "Data";
		String s2 = "Base";

		String s3 = "DataBase";
		String s4 = s1 + s2;
		String s5 = "Data" + "Base";
		String s6 = s4.intern();

		System.out.println(s3 == s4);
		System.out.println(s3 == s5);
		System.out.println(s3 == s6);
		System.out.println(s4 == s6);
		System.out.println(s4.equals(s5));
		System.out.println(s5 == s6);

	}
}
