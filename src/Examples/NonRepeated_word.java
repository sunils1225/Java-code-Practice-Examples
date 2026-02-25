package Examples;

public class NonRepeated_word {
	
	    public static void main(String[] args) {

	        String input = "sunilkumar sthavaramath";
	        input = input.replaceAll(" ", "").toLowerCase();

	        System.out.print("Non-repeated characters: ");

	        for (int i = 0; i < input.length(); i++) {
	            char ch = input.charAt(i);
	            int count = 0;

	            for (int j = 0; j < input.length(); j++) {
	                if (ch == input.charAt(j)) {
	                    count++;
	                }
	            }

	            if (count == 1) {
	                System.out.print(ch + "");
	            }
	        }
	    }
	

}
