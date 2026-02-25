package Examples;

public class SecSmallestNumber {

	public static void main(String[] args) {
	int[]numbers = {10,20,30,24,56,65,80};	
	
    int small = Integer.MAX_VALUE;
    int secsmall = Integer.MAX_VALUE;
    
   for(int num:numbers) {
	  if(num<small) {
		  secsmall=small;
		  small=num;
	  }else if (secsmall>num && num!=small) {
		  secsmall=num;
	  }
   }
    if(secsmall==Integer.MAX_VALUE) {
    	System.out.println("there is no second smallest number:");
    }else{
    	System.out.println("second smallest number is:"+secsmall);
    }
	}

}
