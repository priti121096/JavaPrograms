package hashMap_programs;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class CountWordfromString {

	public static void main(String[] args) {
		String str = "I am an an Indian indian Indian";
		
		Map<String, Integer> occurancecharacter = new HashMap<>();
		
		for(String word: str.split(" ")) {
			occurancecharacter.put(word, occurancecharacter.getOrDefault(word, 0)+1);
			System.out.println(word);
	}
System.out.println(occurancecharacter);

for(Entry<String, Integer> entry :occurancecharacter.entrySet()) {
	System.out.println("{" + entry.getKey() + "-" +entry.getValue()+"}");
	
	//find unique/duplicate
	if(entry.getValue()>1) {
		System.out.println("duplicate"+entry.getValue());
		
	}else
	{
		System.out.println("unique"+entry.getValue());
	}
}


}
}