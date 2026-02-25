package Examples;

public class Permutation_OfString {

	public static void main(String[] args) {
	String str = "abc";
	Permute (str,"");
	}
	static void Permute(String str, String prefix) {
		if(str.length()==0) {
			System.out.println(prefix);
		}else {
			for(int i=0;i<str.length();i++) {
				String rem = str.substring(0,i)+str.substring(i+1);
				Permute(rem,prefix+str.charAt(i));
			}
		}
	}

}
