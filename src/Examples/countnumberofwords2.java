package Examples;
import java.util.LinkedHashMap;
import java.util.Map;

public class countnumberofwords2 {
	public static void main(String[] args) {
	        String str = "this is rakesh".replace(" ", "");
	        
	        // Remove spaces
	        str = str.replace(" ", "");
	        
	        // LinkedHashMap to maintain order
	        Map<Character, Integer> map = new LinkedHashMap<>();

           for(char ch : str.toCharArray()) {
        	   map.put(ch, map.getOrDefault(ch, 0)+1);
           }

	        // Print results
           for(Map.Entry<Character, Integer>entry:map.entrySet()) {
        	   System.out.print(entry.getKey()+"is"+" "+entry.getValue()+ "times");
               }
           }
	   }


