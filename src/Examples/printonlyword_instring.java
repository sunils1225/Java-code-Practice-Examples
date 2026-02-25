package Examples;

public class printonlyword_instring {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        String input = "Sunilkuma1234 123Sthavaramath";

        // Replace all non-digit characters with an empty string
        String lettersonly =  input.replaceAll("[^A-Za-z]"," ");

        // Print the result
        System.out.println("Numbers in the string: " +lettersonly);
	}

}
