package Examples;

import java.util.HashSet;

public class UniqueElementIn_Arra {

	public static void main(String[] args) {
	Integer[] arr = {2,3,1,2,4,5,2,6,3,7};
	HashSet<Integer> unique = new HashSet<>();
	
	for(int num: arr) {
		unique.add(num);
	}
	
	System.out.println("Unique Elements are:");
     for(int num:unique) {
    	 System.out.print(num+" ");
     }
	}

}
