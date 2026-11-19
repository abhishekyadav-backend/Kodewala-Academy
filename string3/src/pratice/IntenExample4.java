package pratice;

public class IntenExample4 {
	public static void main(String[] args) {
		String s1 = "ja";
		String s2 = s1 + "va";
		String s3 = "java";
		String s4 = s2.intern();
		
		System.out.println(s1==s2);
		System.out.println(s2==s3);
		System.out.println(s3==s4);
		System.out.println(s2==s4);
		System.out.println(s2.equals(s3));
	}
}
