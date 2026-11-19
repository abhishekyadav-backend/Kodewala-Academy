package pratice;

public class StringChallenge2 {
public static void main(String[] args) {
	String s1= "java";
	final String s2 ="ja";
	String s3 =s2+"va";
	
	String s4 = new String ("java");
	String s5 = s4.intern();
	
	String s6 ="jav";
	String s7 = s6+"a";
	
	System.out.println(s1==s3);
	System.out.println(s1==s4);
	System.out.println(s1==s5);
	System.out.println(s1==s7);
	System.out.println(s4==s7);
	System.out.println(s4.equals(s7));
}
}
