package Examples;

public class HalfReverseString {

	public static void main(String[] args) {
	String name = "sunilkumar";
	int length = name.length();
    int mid = length/2;
    if(length%2!=0) {
    	mid=mid+1;
    }
    String firstname=name.substring(0, mid);
    String secname=name.substring(mid);
    
    String Rev=new StringBuilder(secname).reverse().toString();
    String output = firstname+Rev;
    System.out.println("Final output:"+output);
	}

}
