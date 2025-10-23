package Map_programs;

import java.util.HashMap;
import java.util.Map;

public class Occurence_of_Number {

	public static void main(String[] args) {
		String s="2345662";
		
		
		int sint = Integer.parseInt(s);
		System.out.println(sint);
		
		
		System.out.println(s.toCharArray());
		
		Map<Character, Integer> NumOccurences = new HashMap<>();
		
		for(char num: s.toCharArray() ) {
			NumOccurences.put(num, NumOccurences.getOrDefault(num, 0)+1);
			
			
		}
		System.out.println(NumOccurences);

	}

}
