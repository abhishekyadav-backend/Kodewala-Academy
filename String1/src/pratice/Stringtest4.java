package pratice;

public class Stringtest4 {
public static void main(String[] args) {
	String s1 = "java";
	String s2 = "ja";
	String s3 = s2+"va";
	
	System.out.println(s1==s3);// false
	System.out.println(s1.equals(s3)); // true
}
}
