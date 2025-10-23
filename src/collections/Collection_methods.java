package collections;

import java.util.ArrayList;
import java.util.Collection;

public class Collection_methods {

	public static void main(String[] args) {
		//cannot access method by creating collection object
		//we need to create object by using subclass
		
	  Collection c= new ArrayList();
	  c.add(c);
	  c.addAll(c);
	  c.clear();
	  c.contains(c);

	}

}
