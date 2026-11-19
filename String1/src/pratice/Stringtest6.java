package pratice;

public class Stringtest6 {
public static void main(String[] args) {
	String a ="Hello";
	String b = "Hel"+"lo";
	String c = new String ("Hello");
	
	System.out.println(a==b);
	System.out.println(b==c);
	System.out.println(a.equals(c)); 
}
}
