package Examples;

import java.util.Scanner;

public class SecLargest_Element {

	public static void main(String[] args) {
	Scanner scan = new Scanner(System.in);
    System.out.println("Enter the Elements in an Array:");
    int n = scan.nextInt();
    
    if(n<2) {
    	System.out.println("Array must contain at least two elements.");
    	return;
    }
    int[] arr = new int[n];
    System.out.println("Enter the elements of the array:");
    for(int i = 0; i<n; i++) {
    	arr[i]=scan.nextInt();
    }
    
    int large = Integer.MIN_VALUE;
    int seclarge = Integer.MIN_VALUE;
    
    for(int i=0; i<n; i++) {
    if(arr[i]>large) {
    	seclarge=large;
    	large=arr[i];
    }else if (arr[i]<large && arr[i]>seclarge) {
    seclarge = arr[i];	
    }
	}
    if(seclarge == Integer.MIN_VALUE) {
    	System.out.println("There is no second largest element (all elements may be equal).");
    } else {
    	System.out.println("second largest number are:"+seclarge);
    }
    scan.close();
    }
	}


