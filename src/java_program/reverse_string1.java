package java_program;

public class reverse_string1 {

	public static void main(String[] args) {
		        String input = "java is a programming language";
		        
		        // Split into words
		        String[] words = input.split(" ");
		        System.out.println(words);
		        
		        String result = "";
		        
		        // Traverse words from last to first
		        for (int i = words.length - 1; i >= 0; i--) {
		            // Reverse each word manually (without StringBuilder)
		            String reversedWord = "";
		            char[] chars = words[i].toCharArray();
		            for (int j = chars.length - 1; j >= 0; j--) {
		                reversedWord += chars[j];  // concatenating char
		            }
		            result += reversedWord + " ";
		        }
		        
		        // Print final result
		        System.out.println(result.trim());
		    }
	}
