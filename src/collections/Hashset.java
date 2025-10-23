package collections;

import java.util.HashSet;
import java.util.Iterator;

public class Hashset {
	
	public static void main(String[] args) {
	
	HashSet<Object> h= new HashSet<>();
	/*h.add("Arun");  
	System.out.println(h.add("varun"));//after add generic will return boolean and duplicates will not allowed
	h.add("Tarun");
	h.add("tarun");
	h.add(3);
	h.add(null);
	
	System.out.println(h); //insertion order is not preserved
	*/
	
	Iterator<Object> itr = h.iterator();
	itr.hasNext();
	itr.next();
	
	}

}
