package Examples;

import java.util.Scanner;

public class SecondSmallest_Element {

	public static void main(String[] args) {
	Scanner scan = new Scanner(System.in);
    System.out.println("Enter the Elements of the array:");
    int n = scan.nextInt();
	
	if(n<2) {
		System.out.println("Array must be greater than two element.");
		return;
	 }
	int[] arr = new int[n];
	System.out.println("Enetr the element are:");
	for(int i =0; i<n; i++) {
		arr[i]=scan.nextInt();
	 }
	int small = Integer.MAX_VALUE;
	int secsmall = Integer.MAX_VALUE;
	
	for(int i=0; i<n; i++) {
		if(arr[i]<small) {
			secsmall=small;
			small=arr[i];
		}else if (arr[i]>small && arr[i]<secsmall){
		 secsmall=arr[i];	
		}
	  }
	if(secsmall == Integer.MAX_VALUE) {
		System.out.println("There is no smallest elements in array:");
	 }else {
		 System.out.println("second smallest element are:"+secsmall);
	 }
	scan.close();
	}

}
