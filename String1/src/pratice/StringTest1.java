package pratice;

public class StringTest1 {
 public static void main(String[] args) {
	String s1 = new String ("java");
	String s2 = new String("java");
	
	System.out.println(s1==s2); //false
	System.out.println(s1.equals(s2)); //true
}
}
