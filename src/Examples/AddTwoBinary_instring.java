package Examples;

import java.util.Scanner;

public class AddTwoBinary_instring {
public static void main(String[] args) {
Scanner scan = new Scanner(System.in);
System.out.println("Enter the first binary number:");
String First = scan.nextLine();

System.out.println("Enter the second binary number:");
String second = scan.nextLine();

int num1 = Integer.parseInt(First, 2);
int num2 = Integer.parseInt(second, 2);

int sum = num1+num2;
String binarysum=Integer.toBinaryString(sum);
System.out.println(binarysum);

}
}
