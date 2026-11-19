package pratice;

public class IntenExample {
public static void main(String[] args) {
	String s1 ="java";
	String s2 = new String ("java");
	String  s3 = s2.intern();
	
	System.out.println(s1==s2);
	System.out.println(s1==s3);
	System.out.println(s1.equals(s2));
		
	
}
}
