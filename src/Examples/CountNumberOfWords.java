package Examples;

public class CountNumberOfWords {
	    public static void main(String[] args) {
	        // Example input string
	        String sentence = "Java is a powerful programming language";

	        // Trim leading and trailing spaces and split by one or more spaces
	       String [] word = sentence.split(" ");

	        // Count of words
	       int countword = word.length;
            System.out.println("The number of words in the string is: " +countword );
	    }
	}


