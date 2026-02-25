package Examples;

import java.util.HashMap;
import java.util.Map;

public class UniqueElement_String {

	public static void main(String[] args) {
    String name = "Sunilkumar Sthavaramath".replaceAll("\\s+", "").toLowerCase();
    Map<Character, Integer>map=new HashMap<>();
    
    for(char c:name.toCharArray()) {
    	map.put(c, map.getOrDefault(c, 0)+1);
    		
    	 }
    System.out.println("Unique elements are:");
    for(Map.Entry<Character, Integer>entry:map.entrySet()) {
    	if(entry.getValue()==1)
    	System.out.print(entry.getKey()+"");
    }
       }
    
	}


