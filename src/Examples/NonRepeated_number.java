package Examples;

public class NonRepeated_number {
	
	    public static void main(String[] args) {

	        int[] number = {3,5,9,8,9,3,3,2,1};

	        System.out.print("Non repeated numbers:");

	        for (int i = 0; i < number.length; i++) {
	            int count = 0;

	            for (int j = 0; j < number.length; j++) {
	                if (number[i] == number[j]) {
	                    count++;
	                }
	            }

	            if (count == 1) {
	                System.out.print(number[i] + " ");
	            }
	        }
	    }
	}


