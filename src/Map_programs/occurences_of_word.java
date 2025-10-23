package Map_programs;

import java.util.HashMap;
import java.util.Map;

public class occurences_of_word {

	public static void main(String[] args) {
		
		String s="I am am an Indian Indian Indian";
		
		Map<String, Integer> wordOcurrence = new HashMap<>();
		
		for(String word: s.split(" ")) {
			wordOcurrence.put(word, wordOcurrence.getOrDefault(word, 0)+1);
			
		}
		System.out.println(wordOcurrence);	
	}
	

}
