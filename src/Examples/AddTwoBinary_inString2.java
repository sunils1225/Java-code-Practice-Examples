package Examples;

public class AddTwoBinary_inString2 {

	public static void main(String[] args) {
    String first = "10100";
    String second = "10101";
    
    int num1 = Integer.parseInt(first, 2);
    int num2 = Integer.parseInt(second,2);
    
    int sum = num1+num2;
    String binarysum=Integer.toBinaryString(sum);
    System.out.println(binarysum);
    System.out.println(sum);

	}

}
