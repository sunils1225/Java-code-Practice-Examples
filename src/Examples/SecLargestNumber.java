package Examples;

public class SecLargestNumber {

	public static void main(String[] args) {
	int[]numbers = {10,20,30,24,56,65,80};
	
	int largest = Integer.MIN_VALUE;
	int seclargest = Integer.MIN_VALUE;
	
for(int num:numbers) {
if(num>largest) {
	seclargest=largest;
	largest=num;
}else if(seclargest>num && num!=largest){
	seclargest=num;	
}
}
   if(seclargest == Integer.MIN_VALUE) {
	System.out.println("there is largest numbers:");   
   }else {
	   System.out.println("largest number is:"+seclargest);
   }
	}

}
