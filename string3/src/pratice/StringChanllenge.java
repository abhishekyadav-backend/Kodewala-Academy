package pratice;

import java.awt.Graphics2D;

public class StringChanllenge {
public static void main(String[] args) {
	String s1 ="Code";
	String s2 = new String("Code");
	String s3 = s2.intern();
	String s4 ="co"+"de";
	String s5 = s1+"";
	System.out.println(s1==s2);
	System.out.println(s1==s3);
	System.out.println(s1==s4);
	System.out.println(s1==s5);
	System.out.println(s2.equals(s5));
}
}
