package Examples;

public class printonlynumber_string {
	
	    public static void main(String[] args) {
	        String input = "Sunil1234kuma 123Stha";

	        // Replace all non-digit characters with an empty string
	        String numbersonly = input.replaceAll("\\D+", "");

	        // Print the result
	        System.out.println("Numbers in the string: " + numbersonly);
	    }
	}


