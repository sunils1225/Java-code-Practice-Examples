package Examples;

import java.util.Scanner;

public class Palindrom {

	public static void main(String[] args) {
	Scanner scan = new Scanner(System.in);
	
    String org = scan.nextLine();
    String cln = org.replaceAll("\\s+", "");
    String rev = new StringBuilder(cln).reverse().toString();
    
    if(cln.equals(rev)) {
    	System.out.println("is palindrom:");
    }else  {
    	System.out.println("not palindrom:");
    }
    scan.close();
	}

}
