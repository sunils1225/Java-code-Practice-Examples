package Examples;

public class RemoveSpace_ReverseString {

	public static void main(String[] args) {
	String input = "Sunil Kumar";
	String nospace = input.replaceAll(" ", "");
	String reverse = new StringBuilder(nospace).reverse().toString();
	
	System.out.println(input);
	System.out.println(nospace);
	System.out.println(reverse);

	}

}
