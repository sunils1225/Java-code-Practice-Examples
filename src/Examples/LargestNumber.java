package Examples;

public class LargestNumber {

	public static void main(String[] args) {
	int [] number = {10,20,30,40,50,60,70,80};
	 int largest = Integer.MIN_VALUE;
	 for(int num:number) {
     if(num>largest) {
    	 largest=num;
     }
		 
	 }
	 System.out.println(largest);

	}

}
