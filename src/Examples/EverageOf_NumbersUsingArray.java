package Examples;

public class EverageOf_NumbersUsingArray {

	public static void main(String[] args) {
	int[] arr = {5,10,15,20,25,30};
	int sum=0;
	for(int num:arr){
	sum+=num;	
	}
    double output=sum/arr.length;
    System.out.println(+output);
	}

}
