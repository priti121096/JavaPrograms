package collections;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class find_duplicate_using_hashmap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		List<String> names = Arrays.asList("Ravi","Pooja","Arun","Ravi","tarun","Pooja");
		
		Map<String, Integer> map = new HashMap<>();
		
		for(String name : names) {
			map.put(name, map.getOrDefault(name, 0) + 1); //[Ravi,0], [Pooja,0],[Arun,0],[Ravi,1]
			
		}
		System.out.println("duplicates are:");
		for(Map.Entry<String, Integer> entry :map.entrySet()) {
			if(entry.getValue()>1) {
				System.out.println(entry.getKey());
			}

			
			
		}
		
	}

}
