package Examples;

import java.util.LinkedHashMap;
import java.util.Map;

public class RepeatedWords {

	public static void main(String[] args) {
    String input = "SunilKumar Sthavaramath".replaceAll("\\s+", "").toLowerCase();
    Map<Character, Integer> frequencymap=new LinkedHashMap<>();
    
    for(char c:input.toCharArray()) {
    	frequencymap.put(c, frequencymap.getOrDefault(c, 0)+1);
    }	
    System.out.println("Repeated words are:");
    for(Map.Entry<Character, Integer>entry:frequencymap.entrySet()) {
    	if(entry.getKey()>=1)
    	System.out.println(entry.getKey()+"is"+entry.getValue());
       }
    
      }
	}
  
