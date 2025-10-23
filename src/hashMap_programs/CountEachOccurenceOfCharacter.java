package hashMap_programs;

import java.util.HashMap;
import java.util.Map;

public class CountEachOccurenceOfCharacter {

	public static void main(String[] args) {
		
		String str = "Mooh&%$#()aaaann";
		
		Map<Character, Integer> occurancecharacter = new HashMap<>();
		
		//remove special char and display only char occurence
		
		for(char c : str.toCharArray()) {
			
					occurancecharacter.put(c, occurancecharacter.getOrDefault(c, 0)+1);
			
		}
		System.out.println(occurancecharacter);
		

	}

}
