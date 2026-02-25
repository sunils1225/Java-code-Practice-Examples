package Examples;


	import java.util.HashSet;
	import java.util.Set;

	public class uniquecharUsing_SetMethod {
	    public static void main(String[] args) {
	        String name = "characters";

	        Set<Character> uniqueChars = new HashSet<>();

	        for (char c : name.toCharArray()) {
	            uniqueChars.add(c);
	        }

	        System.out.println("Unique characters: " + uniqueChars);
	    }
	}


