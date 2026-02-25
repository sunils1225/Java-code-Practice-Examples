package Examples;

public class PrintEven_OddNumberInArray {

	public static void main(String[] args) {
	int [] number = {1,2,3,4,5,6,7,8};
    int n = number.length;
    System.out.println("Odd number:");
    for(int i=0; i<n;i++) {
    	if(number[i]%2!=0) {
    		System.out.println(number[i]);
    	}
      }
    System.out.println("Even number:");
    for(int i=0; i<n; i++) {
    	if(number[i]%2==0) {
    		System.out.println(number[i]);
    	}
    }
	}

}
