package Examples;

public class printonly_owels {

	public static void main(String[] args) {
	String name = "sunilkumar";
	String ovwels ="";
	for(int i =0;i<name.length();i++) {
		char ch = name.charAt(i);
		
		if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
			ovwels +=ch+"";
		   }
	   }
     System.out.println("output:"+ovwels);
	}

}
