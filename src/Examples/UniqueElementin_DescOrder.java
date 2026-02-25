package Examples;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

public class UniqueElementin_DescOrder {

	public static void main(String[] args) {
	int[]arr1 = {10,20,30,40,50,60,70};
	int[]arr2 = {30,40,50,60,80,90,100,110};

	Set<Integer>set1 = new HashSet<>();
	Set<Integer>set2 = new HashSet<>();
	
	for(int num:arr1) {
		set1.add(num);
	  }
	for(int num:arr2) {
		set2.add(num);
	  }
    Set<Integer>unique =  new TreeSet<>(Collections.reverseOrder());
    for(int num:set1) {
    	if(!set2.contains(num)) {
    		unique.add(num);
    	}
    }
	for(int num:set2) {
		if(!set1.contains(num)) {
			unique.add(num);
			}
	     }
	System.out.println("Unilque elements in descending order:");
	for(int num:unique) {
		System.out.println(num+"");
	}
	}

}
