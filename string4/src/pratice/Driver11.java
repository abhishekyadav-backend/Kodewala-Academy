package pratice;

public class Driver11 {
public static void main(String[] args) {
	final StringBuilder sb = new StringBuilder("Hi");
	sb.append(" java");
	// compilation Error sb = new StringBuilder("Hello");
	System.out.println(sb);
}
}
