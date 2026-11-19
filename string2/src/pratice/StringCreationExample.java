package pratice;

public class StringCreationExample {

	public static void main(String[] args) {
		//Using string literal
		String s1 = "kodewala";
		String s2 = "kodewala";

		// Using the new keyword
		
		String s3 = new String ("kodewala");
		String s4 = new String ("kodewala");
		
		//compare  the memory address
		System.out.println("s1=s2:"+(s1==s2));//true
		System.out.println("s3=s4:"+(s3==s4));//false
		System.out.println("s1==s3:"+(s1==s3));//false
		
		// comparing content .Meaningfully or not.
		System.out.println("s1.equals(s2):"+s1.equals(s2));//true
		System.out.println("s3.equals(s4):"+s3.equals(s4));//true
		System.out.println("s1.equals(s3):"+s1.equals(s3));//true
	}

}
