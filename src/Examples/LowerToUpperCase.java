package Examples;

public class LowerToUpperCase {

	public static void main(String[] args) {
	String input = "sunil kumar";
	String split = input.replaceAll(" ", "");
	String output = split.toUpperCase();
	System.out.println(output);

	}
  }
