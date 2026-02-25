package Examples;

import java.util.HashMap;

public class CountTrpeatedNumbers {

	public static void main(String[] args) {
	int[] numbers = {1,2,3,1,5,2,8,3,6,5,9};
    HashMap<Integer, Integer>Frequencymap=new HashMap<>();
    for(int num:numbers) {
    	Frequencymap.put(num, Frequencymap.getOrDefault(num, 0)+1);
    }
   for(Integer key:Frequencymap.keySet()) {
	   System.out.print(key+"is"+" "+Frequencymap.get(key)+"times");
     }
    }
}
