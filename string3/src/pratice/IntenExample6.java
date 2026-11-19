package pratice;

public class IntenExample6 {
public static void main(String[] args) {
	String s1 = new String ("Spring");
	String s2 =s1.intern();
	
	String s3 = "Spring";
	String s4 = new String ("Spring").intern();
	
	
	System.out.println(s1==s2);//f
	System.out.println(s2==s3);//t
	System.out.println(s3==s4);//t
	System.out.println(s1.equals(s4));//t
	System.out.println(s1==s4);//f
}
}
