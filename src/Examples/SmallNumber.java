package Examples;

public class SmallNumber {

	public static void main(String[] args) {
		int [] number = {10,20,30,40,50,60,70,80};
		 int small = Integer.MAX_VALUE;
		 for(int num:number) {
	     if(num<small) {
	    	 small=num;
	     }
			 
		 }
		 System.out.println(small);

	}

}
