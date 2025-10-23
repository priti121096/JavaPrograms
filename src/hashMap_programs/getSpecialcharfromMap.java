package hashMap_programs;

import java.util.HashMap;
import java.util.Map;

public class getSpecialcharfromMap {

	public static void main(String[] args) {
		String str = "Mooh&%$#()aaaann";
		
		Map<Character, Integer> occurancecharacter = new HashMap<>();
		
		//remove special char and display only char occurence
		
		for(char c : str.toCharArray()) {
		
		//if(Character.isLetter(c)) {
		//	occurancecharacter.put(c, occurancecharacter.getOrDefault(c, 0)+1);	
		//}
		if(!Character.isLetter(c)) {
			occurancecharacter.put(c, occurancecharacter.getOrDefault(c, 0)+1);	
		}
		
		
		}
		System.out.println("Character occurrences (only special character):");
        for (Map.Entry<Character, Integer> entry : occurancecharacter.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
		
	

	}

	}

