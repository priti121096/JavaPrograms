package remove_charactes;

public class removeduplicatecharfromstring {

	public static void main(String[] args) {
		// using stringbulder
		
		String str = "Welcome too japaan";
		
		StringBuilder result =new StringBuilder();
		
		for(char ch:str.toCharArray()) {
	//.toCharArray() is a method of the String class that converts a string into an array of characters (char[]
		if(result.indexOf(String.valueOf(ch))==-1){
			result=result.append(ch);
		}	
		}
		System.out.println(result.toString());

	}

}
