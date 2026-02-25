package Examples;

public class CapitalizeWords_eachword {
	
	    public static void main(String[] args) {

       String name = "java program";
       String[] words = name.split(" ");
       StringBuilder sb = new StringBuilder();
       for(String word:words) {
    	   sb.append(word.substring(0,1).toUpperCase()).append(word.substring(1)).append(" ");
       }
       System.out.println(sb.toString().trim());
	    }
	}


