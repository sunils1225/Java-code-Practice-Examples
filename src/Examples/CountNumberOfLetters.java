package Examples;

public class CountNumberOfLetters {

	    public static void main(String[] args) {
        String str = "Java is a powerful programming language";
        int count = 0;
        
        for(int i=0; i<str.length();i++) {
        	char ch =str.charAt(i);
        
        	if(Character.isLetter(ch)) ;
        		count++;
        		}
          System.out.println(count);
        }
       
}

