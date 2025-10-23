package collections;

import java.util.ArrayList;
import java.util.Iterator;

public class array_list {

	public static void main(String[] args) {
		ArrayList list = new ArrayList();
		list.add("Arun");
		list.add("Tarun");
		list.add("Varun");
		list.add(null);
		
		//if we create object of child class of lisst interface we can inherit all methods fromparent
		//purpose of arraylist-grouping individual obkject
		//adding object into the arraylist using add() method
		//printing the arraylist-[]
		//retriving the object from arraylist using get() method-object will return
		//to find size of array using size()
		//duplicates are allowed
		//using foe and for-each loop can retrive objects
		//insertion order is preserved
		//null insertion is allowed
		//remove object from arrayList
		//array is resizable array(insertion deletion allowed
		
		//print lsit of array
		System.out.println(list);  //[Arun, Tarun, Varun,null]
		
		//retriving the object from arraylist using get() method
		
		Object obj = list.get(0);
		list.get(2);
		list.get(1);
		System.out.println(obj);
		System.out.println(list.get(3));
		System.out.println(list.get(1));
		
		//to find size of array using size()
		System.out.println(list.size());
		
		//remove object
		//list.remove(0);
		System.out.println(list.size());
		
		//for loop
		/*for(int i=0; i<list.size();i++) {
			System.out.println(list.get(i));
		}*/
		list.add("karun");
		System.out.println(list);
		
		//for each
		for(Object temp: list) {
			
			System.out.println(temp);
		
		}
		//iterator object
		Iterator itr=list.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
		
		
		//clear() used to remove all object from arraylist
		
	}

}
