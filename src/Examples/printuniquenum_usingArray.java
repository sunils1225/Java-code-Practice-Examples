package Examples;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class printuniquenum_usingArray {

	public static void main(String[] args) {//throws java.lang.Exception{
    Integer[] arr = {1,2,3,4,5,2,4,1,7,9,7};
    Set<Integer> unique = new HashSet<>(Arrays.asList(arr));
    System.out.println("Unique numbers are:"+unique);
	}

}
