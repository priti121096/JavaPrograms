package collections;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class duplicate_element {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<String> list = new ArrayList<>();
		list.add("Varun");
		list.add("Tarun");
		list.add("Karun");
		list.add("Aarun");
		list.add("Varun");
		list.add("Karun");
		
		System.out.println(list);
		
		Set<String> unique = new HashSet<>();
	    Set<String> duplicates = new HashSet<>();
	    
	    for(String name : list) {
	    	
	    	if(!unique.add(name)) {
	    		duplicates.add(name);
	    		
	    		
	    	}else {
	    		unique.add(name);
	    	}
	    	
	    	
	    }
	    System.out.println("duplicates" +duplicates);
	    System.out.println("unique" +unique);
	    

	
	}

}
