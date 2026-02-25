package Examples;

public class GreatestOfThreeNumbers {

	public static void main(String[] args) {
	int a = 50;
	int b = 100;
    int c = 20;
    
    if(a>b && a>c) {
    	System.out.println("a is greater");
    }else if (b>a && b>c) {
    	System.out.println("b is greater");
    }else if(c>a && c>b){
    	System.out.println("c is greater");
      }
	}
}
