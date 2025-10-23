package collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.ListIterator;

public class to_array {

	public static void main(String[] args) {
		// using toArray -conevrt to arraylist to array
		ArrayList<String> list = new ArrayList<>();
		list.add("Varun");
		list.add("Tarun");
		list.add("Karun");
		list.add(1, "Aarun");
		
		
		Object[] arr = list.toArray();
		System.out.println(arr[0]);
		
		//add() method from list contains (index,object)
		System.out.println(list); //it will add aarun at index 1
		
		
		//removing object from perticular index
		String removedObj = list.remove(1);
		System.out.println("Object" +removedObj+ "removed from list");
		System.out.println(list);
		
		//set(index,Object)-replace aobject
		String replaceObj = list.set(1, "Mottori");
		System.out.println(list);
		
		//indexOf()-to retrive object index
		//if not exists it will return -1
		System.out.println(list.indexOf("Karun"));
		
		//lastIndexOf()-return last occurence object index value
		list.add("Karun");
		System.out.println(list.lastIndexOf("Karun"));
		
		//sorting
		Collections.sort(list);
		System.out.println(list);
		
		//iterator()-from collection
		//listIterator()-from list interface,advanced version of iterator method,return type is listIterator
		
		//iterator -use to iterate and retriving object
		//itrator use hasNext /Next() method to check object is being next or not
		
		
		/*Iterator<String> itr = list.iterator();
		while(itr.hasNext()){
			System.out.println(itr.next());
		}
		*/
		ListIterator<String> listItr = list.listIterator();
		while(listItr.hasPrevious()) {
			System.out.println(listItr.previous());
		}
		
	}

}
