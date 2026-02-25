package Examples;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class CommonElement {

	public static void main(String[] args) {
	int[]row1 = {10,20,30,40,50,60,70};
	int[]row2 = {20,40,50,70,80,90,100};
	
	Set<Integer>set1 = new HashSet<>();
	Set<Integer>set2 = new HashSet<>();
	
	for(int num:row1) {
		set1.add(num);
	}

	for(int num:row2) {
		set2.add(num);
	}
	
	set1.retainAll(set2);
	List<Integer>common=new ArrayList<>(set1);
	Collections.sort(common);
	System.out.println("common elements are:");
	for(int num:common) {
		System.out.println(+num);
	}
	 }
    }
