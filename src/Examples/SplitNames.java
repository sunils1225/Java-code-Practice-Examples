package Examples;

public class SplitNames {

	public static void main(String[] args) {
	String name = "Sunilkumar Sthavaramath";
	String[]nameparts = name.split(" ");
	if(nameparts.length>=2) {
	String firstname = nameparts[0];
	String lastname = nameparts[1];
	
	System.out.println("FirstName:"+firstname);
	System.out.println("LastName:"+lastname);
	}
	else  {
		System.out.println("");
	  }
	 }

	}
  
