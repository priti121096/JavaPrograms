package remove_charactes;

public class sumofdigitfrom_string {

	public static void main(String[] args) {
		
		//In Java, .toCharArray() is a method of the String class that converts the string into an array of char (characters)
		String str = "a2b1c34";
		int result =0;
		char[] charArray = str.toCharArray(); //convert string to array -Example: "a2b1c34" → ['a', '2', 'b', '1', 'c', '3', '4']
		
		for(char c:charArray) {
			if (Character.isDigit(c)) { //character os wrapper class used to check digit from string
				result =result+Character.getNumericValue(c);
			}
			
		}
		System.out.println("sum of digit"+result);
	}

}
