package Examples;

public class RemoveOvwelsGivenString {

	public static void main(String[] args) {
	String name = "Test Automation engineer";
	String ovwels = "aeiouAEIOU";
	String op = "";
	for(char c:name.toCharArray()) {
		if(ovwels.indexOf(c)==-1) {
			op=op+c;
		}
	}
      System.out.println(op);
	}

}
