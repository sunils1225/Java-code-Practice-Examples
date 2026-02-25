package Examples;
public class FirstLetterWords {
    public static void main(String[] args) {
        String input = "Soruru Ukekk Nirrj Irruu Loror";
        String[] words = input.split(" ");
        
        String output = "";

        for (String word : words) {
            output = output + word.charAt(0);
        }

        System.out.println(output);
    }
}
