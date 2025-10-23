package Hashset_program;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class second_duplicate {

	public static void main(String[] args) {
int[] arr = {1,1,2,4,2,4,5,6,7,8};
		
		Map<Integer,Integer> occurancenum =  new HashMap<>();
		
		for(int num: arr) {
			occurancenum.put(num, occurancenum.getOrDefault(num, 0)+1);
		
		}
	int duplicate =0;
		for(Entry<Integer, Integer> entry:occurancenum.entrySet()) {
			System.out.println("{"+entry.getKey()+ "-" +entry.getValue() +"}");
			
			if(entry.getValue()==1) {      //unique value
				System.out.println("unique value" +entry.getKey());
			}else {
				System.out.println("duplicate value" +entry.getKey());
			}
			
			
			if(entry.getValue()>1) {
				duplicate++;
			}
			
			if(duplicate==2) {
				System.out.println("second duplicate" +entry.getValue());
			}

		

	}

}
}
